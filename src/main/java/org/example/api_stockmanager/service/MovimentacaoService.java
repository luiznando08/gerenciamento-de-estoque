package org.example.api_stockmanager.service;


import jakarta.transaction.Transactional;
import org.example.api_stockmanager.model.Movimentacao;
import org.example.api_stockmanager.model.Produto;
import org.example.api_stockmanager.model.Usuario;
import org.example.api_stockmanager.repository.MovimentacaoRepository;
import org.example.api_stockmanager.repository.ProdutoRepository;
import org.example.api_stockmanager.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final ProdutoRepository produtoRepository;
    private final UsuarioRepository usuarioRepository;

    public MovimentacaoService(
            MovimentacaoRepository movimentacaoRepository,
            ProdutoRepository produtoRepository,
            UsuarioRepository usuarioRepository) {

        this.movimentacaoRepository = movimentacaoRepository;
        this.produtoRepository = produtoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Movimentacao registrar(Movimentacao movimentacao) {

        // Busca o produto
        Produto produto = produtoRepository.findById(
                movimentacao.getProduto().getId()
        ).orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        // Busca o usuário
        Usuario usuario = usuarioRepository.findById(
                movimentacao.getUsuario().getId()
        ).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        int quantidade = movimentacao.getQuantidade();

        if (quantidade <= 0){
            throw new RuntimeException("a quantidade deve ser maior que zero");
        }

        if (movimentacao.getTipo().equalsIgnoreCase("ENTRADA")){
            produto.setQuantidade(produto.getQuantidade() + quantidade);

        }else if (movimentacao.getTipo().equalsIgnoreCase("SAIDA")){
            if (quantidade > produto.getQuantidade()){
                throw new RuntimeException("Estoque insuficiente");
            }

            produto.setQuantidade(produto.getQuantidade()- quantidade);
        }else {
            throw new RuntimeException("Tipo de movimentação inválido");
        }

        movimentacao.setProduto(produto);
        movimentacao.setUsuario(usuario);
        movimentacao.setData(LocalDateTime.now());

        produtoRepository.save(produto);

        return movimentacaoRepository.save(movimentacao);
    }

}
