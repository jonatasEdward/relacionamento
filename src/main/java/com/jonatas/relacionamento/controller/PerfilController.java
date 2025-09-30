package com.jonatas.relacionamento.controller;

import com.jonatas.relacionamento.entity.Perfil;
import com.jonatas.relacionamento.entity.Usuario;
import com.jonatas.relacionamento.service.PerfilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/perfil")
public class PerfilController {

    @Autowired
    private PerfilService perfilService;

    @GetMapping("/{id}")
    public Perfil findById(Long id){
        return perfilService.findById(id);
    }

    @GetMapping
    public List<Perfil> findAll(){
        return perfilService.findAll();
    }

    @PostMapping
    public Perfil save(@RequestBody Perfil usuario){
        return perfilService.save(usuario);
    }

    @PutMapping
    public Perfil update(@RequestBody Perfil usuario){
        return perfilService.update(usuario);
    }

    @DeleteMapping
    public void delete(@RequestBody Perfil usuario){
        perfilService.delete(usuario);
    }

}
