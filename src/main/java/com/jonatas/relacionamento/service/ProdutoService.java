package com.jonatas.relacionamento.service;

import com.jonatas.relacionamento.entity.Produto;
import com.jonatas.relacionamento.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto findById(Long id){
        return produtoRepository.findById(id).get();
    }

    public List<Produto> findAll(){
        return produtoRepository.findAll();
    }

    public Produto save(Produto usuario){
        produtoRepository.save(usuario);
        return usuario;
    }

    public void delete(Produto usuario){
        produtoRepository.delete(usuario);
    }

    public Produto update(Produto usuario){
        return produtoRepository.save(usuario);
    }
}
