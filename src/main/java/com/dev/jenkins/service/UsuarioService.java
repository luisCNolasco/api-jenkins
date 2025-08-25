package com.dev.jenkins.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dev.jenkins.model.Usuario;

@Service
public class UsuarioService {

    public List<Usuario> findAll(){
        return List.of(new Usuario("Luis", "luis@gmail.com", 30),new Usuario("Leonardo", "leo@gmail.com", 15));
    }
}
