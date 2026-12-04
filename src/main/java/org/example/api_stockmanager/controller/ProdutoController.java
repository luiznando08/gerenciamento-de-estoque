
package org.example.api_stockmanager.controller;

import org.example.api_stockmanager.model.Categoria;
import org.example.api_stockmanager.model.Produto;
import org.example.api_stockmanager.repository.CategoriaRepository;
import org.example.api_stockmanager.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.events.Event;

import java.util.List;

@RestController
@RequestMapping("/produtos")
@CrossOrigin(origins = "*")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProdutoController(
            ProdutoRepository produtoRepository,
            CategoriaRepository categoriaRepository) {

        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping("/listar_todos")
    public List<Produto> listarTodosProdutos() {
        return produtoRepository.findAll();
    }
    @GetMapping
    public List<Produto> listarProdutos() {
        return produtoRepository.findByAtivo();
    }


    @PostMapping
    public Produto cadastrarProduto(@RequestBody Produto produto) {
        Categoria categoria = categoriaRepository.findById(produto.getCategoria().getId())
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        if (!Boolean.TRUE.equals(categoria.getAtivo())) {
            throw new RuntimeException("Essa categoria está inativa");
        }

        produto.setCategoria(categoria);

        return produtoRepository.save(produto);
    }

    @GetMapping("/estoque-baixo")
    public List<Produto> listarEstoqueBaixo() {
        return produtoRepository.listarProdutosComEstoqueBaixo();
    }
    @PutMapping("/{id}")
    public Produto atualizarProduto(@PathVariable Long id, @RequestBody Produto dados) {

        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produto.setNome(dados.getNome());
        produto.setDescricao(dados.getDescricao());
        produto.setCategoria(dados.getCategoria());
        produto.setPrecoCompra(dados.getPrecoCompra());
        produto.setPrecoVenda(dados.getPrecoVenda());
        produto.setEstoqueMinimo(dados.getEstoqueMinimo());

        return produtoRepository.save(produto);
    }

    @DeleteMapping("/{id}")
    public Produto desativarProduto(@PathVariable Long id) {

        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produto.setAtivo(false);

        return produtoRepository.save(produto);
    }


}

