package org.example.api_stockmanager.repository;

import org.example.api_stockmanager.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria,Long> {

    List<Categoria> findByAtivoTrue();
    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Categoria c WHERE c.nome_categoria = :nome")
    boolean existsByNome(@Param("nome") String nome);
}
