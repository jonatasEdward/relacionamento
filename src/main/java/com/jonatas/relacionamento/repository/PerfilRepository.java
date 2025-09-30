package com.jonatas.relacionamento.repository;

import com.jonatas.relacionamento.entity.Perfil;
import com.jonatas.relacionamento.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfilRepository extends JpaRepository<Perfil, Long> {
}
