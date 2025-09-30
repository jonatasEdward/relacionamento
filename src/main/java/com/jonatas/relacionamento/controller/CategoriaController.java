package com.jonatas.relacionamento.controller;

import com.jonatas.relacionamento.entity.Categoria;
import com.jonatas.relacionamento.entity.Perfil;
import com.jonatas.relacionamento.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping("/{id}")
    public Categoria findById(Long id){
        return categoriaService.findById(id);
    }

    @GetMapping
    public List<Categoria> findAll(){
        return categoriaService.findAll();
    }

    @PostMapping
    public Categoria save(@RequestBody Categoria usuario){
        return categoriaService.save(usuario);
    }

    @PutMapping
    public Categoria update(@RequestBody Categoria usuario){
        return categoriaService.update(usuario);
    }

    @DeleteMapping
    public void delete(@RequestBody Categoria usuario){
        categoriaService.delete(usuario);
    }

}
