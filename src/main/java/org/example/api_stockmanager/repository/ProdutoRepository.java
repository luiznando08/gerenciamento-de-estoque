
package org.example.api_stockmanager.repository;

import org.example.api_stockmanager.model.Movimentacao;
import org.example.api_stockmanager.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    @Query("SELECT p FROM Produto p WHERE p.quantidade <= p.estoqueMinimo")
    List<Produto> listarProdutosComEstoqueBaixo();

    @Query("SELECT p FROM Produto p WHERE p.ativo = true")
    List<Produto> findByAtivo();
    boolean existsByCategoria_IdAndAtivoTrue(Long categoriaId);






}

