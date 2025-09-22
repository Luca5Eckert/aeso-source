package com.aeso.source.service;

import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.exception.EmailException;
import com.aeso.source.model.usuario.exception.UsuarioException;
import com.aeso.source.repository.UsuarioRepository;

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void adicionarUsuario(Usuario usuario) {
        if(usuario == null){
            throw new UsuarioException("Usuário não pode ser nulo");
        }

        if(usuarioRepository.buscarPorEmail(usuario.getEmail()).isPresent()) throw new EmailException("Email não pode ser repetido");

        usuarioRepository.adicionar(usuario);
    }

    public Usuario buscarUsuarioPorId(long id) {
        return usuarioRepository.buscarPorId(id).orElseThrow( () -> new UsuarioException("Usuário não encontrado com o id: " + id));
    }

}
