package org.example.api_stockmanager.controller;

import jakarta.persistence.Id;
import org.example.api_stockmanager.model.Categoria;
import org.example.api_stockmanager.model.Produto;
import org.example.api_stockmanager.repository.CategoriaRepository;
import org.example.api_stockmanager.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria")
@CrossOrigin(origins = "*")


public class CategoriaController {

    private final CategoriaRepository categoriaRepository;
    private final ProdutoRepository produtoRepository;

    public CategoriaController(
            CategoriaRepository categoriaRepository,
            ProdutoRepository produtoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.produtoRepository = produtoRepository;
    }

    @GetMapping
    public List<Categoria> listarCategoria(){
        return categoriaRepository.findByAtivoTrue();
    }

    @GetMapping("/listar_todos")
    public List<Categoria> listarTodosCategorias() {
        return categoriaRepository.findAll();
    }
    @PostMapping
    public Categoria cadastrarCategoria(@RequestBody Categoria categoria){


        if (categoriaRepository.existsByNome(categoria.getNome_categoria())){
            throw new RuntimeException("Não é possível colocar categorias de nomes ja existentes");

        }
        return categoriaRepository.save(categoria);
    }
    @PutMapping("/{id}")
    public Categoria atualizarCategoria(@PathVariable Long id, @RequestBody Categoria dados) {

        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));



        categoria.setNome_categoria(dados.getNome_categoria());
        categoria.setDescricao_categoria(dados.getDescricao_categoria());

        return categoriaRepository.save(categoria);
    }

    @DeleteMapping("/{id}")
    public Categoria desativarCategoria(@PathVariable Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        if (produtoRepository.existsByCategoria_IdAndAtivoTrue(id)) {
            throw new RuntimeException(
                    "Não é possível desativar uma categoria que possui produtos ativos"
            );
        }

        categoria.setAtivo(false);

        return categoriaRepository.save(categoria);
    }
}
