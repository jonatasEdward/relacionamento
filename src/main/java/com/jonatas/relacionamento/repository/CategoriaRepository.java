package com.jonatas.relacionamento.repository;

import com.jonatas.relacionamento.entity.Categoria;
import com.jonatas.relacionamento.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
