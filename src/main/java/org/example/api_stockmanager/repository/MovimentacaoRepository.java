package org.example.api_stockmanager.repository;
import org.example.api_stockmanager.model.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao , Long> {

    List<Movimentacao> findByProdutoId(Long produtoId);
    List<Movimentacao> findByTipo(String ProdutoTipo);
    List<Movimentacao> findByDataBetween(
            LocalDateTime inicio,
            LocalDateTime fim
    );
    List<Movimentacao> findAllByOrderByDataDesc();
}
