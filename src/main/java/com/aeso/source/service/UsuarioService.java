package com.aeso.source.service;

import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.repository.UsuarioRepository;

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    //aplica as regras de negocio do usuario
    //delega para o repositorio adicionar o usuario
    public void adicionarUsuario(Usuario usuario) {
        usuarioRepository.adicionar(usuario);
    }
}
