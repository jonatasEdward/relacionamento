package com.jonatas.relacionamento.service;

import com.jonatas.relacionamento.dto.CategoriaDTO;
import com.jonatas.relacionamento.entity.Categoria;
import com.jonatas.relacionamento.repository.CategoriaRepository;
import com.jonatas.relacionamento.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    ProdutoRepository produtoRepository;

    public Categoria findById(Long id){
        return categoriaRepository.findById(id).get();
    }

    public List<Categoria> findAll(){
        return categoriaRepository.findAll();
    }

    public Categoria save(Categoria usuario){
        categoriaRepository.save(usuario);
        return usuario;
    }

    public void delete(Categoria usuario){
        categoriaRepository.delete(usuario);
    }

    public Categoria update(Categoria usuario){
        return categoriaRepository.save(usuario);
    }

    public CategoriaDTO toDTO(Categoria categoria){
        var produto = this.produtoRepository.findByCategoriaId(categoria.getId());
        return new CategoriaDTO(categoria.getId(), categoria.getDescricao(), produto);
    }
}
