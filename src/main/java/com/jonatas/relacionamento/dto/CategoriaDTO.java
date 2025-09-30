package com.jonatas.relacionamento.dto;

import com.jonatas.relacionamento.entity.Produto;

import java.util.List;

public record CategoriaDTO(Long id,
                           String descricao,
                           List<Produto> produtos) {
}
