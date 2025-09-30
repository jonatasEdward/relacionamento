package com.jonatas.relacionamento.repository;

import com.jonatas.relacionamento.entity.Categoria;
import com.jonatas.relacionamento.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByCategoriaId(Long id);

    @Query(value = "select * from TB_PRODUTO where categoria_id = :id", nativeQuery = true)
    List<Produto> buscaPorCategoriaId(@PathVariable("id") Long id);

    @Query("SELECT p FROM Produto p WHERE p.categoria.id = :id")
    List<Produto> buscaPorCategoriaIdJpql(@PathVariable("id") Long id);
}
