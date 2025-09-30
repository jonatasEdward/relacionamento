package com.jonatas.relacionamento.service;

import com.jonatas.relacionamento.entity.Usuario;
import com.jonatas.relacionamento.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario findById(Long id){
        return usuarioRepository.findById(id).get();
    }

    public List<Usuario> findAll(){
        return usuarioRepository.findAll();
    }

    public Usuario save(Usuario usuario){
        usuarioRepository.save(usuario);
        return usuario;
    }

    public void delete(Usuario usuario){
        usuarioRepository.delete(usuario);
    }

    public Usuario update(Usuario usuario){
        return usuarioRepository.save(usuario);
    }
}
