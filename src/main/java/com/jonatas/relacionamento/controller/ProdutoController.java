package com.jonatas.relacionamento.controller;

import com.jonatas.relacionamento.entity.Categoria;
import com.jonatas.relacionamento.entity.Produto;
import com.jonatas.relacionamento.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/produto")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping("/{id}")
    public Produto findById(Long id){
        return produtoService.findById(id);
    }

    @GetMapping
    public List<Produto> findAll(){
        return produtoService.findAll();
    }

    @PostMapping
    public Produto save(@RequestBody Produto usuario){
        return produtoService.save(usuario);
    }

    @PutMapping
    public Produto update(@RequestBody Produto usuario){
        return produtoService.update(usuario);
    }

    @DeleteMapping
    public void delete(@RequestBody Produto usuario){
        produtoService.delete(usuario);
    }

}
