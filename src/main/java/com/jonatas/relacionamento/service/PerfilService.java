package com.jonatas.relacionamento.service;

import com.jonatas.relacionamento.entity.Perfil;
import com.jonatas.relacionamento.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository perfilRepository;

    public Perfil findById(Long id){
        return perfilRepository.findById(id).get();
    }

    public List<Perfil> findAll(){
        return perfilRepository.findAll();
    }

    public Perfil save(Perfil usuario){
        perfilRepository.save(usuario);
        return usuario;
    }

    public void delete(Perfil usuario){
        perfilRepository.delete(usuario);
    }

    public Perfil update(Perfil usuario){
        return perfilRepository.save(usuario);
    }
}
