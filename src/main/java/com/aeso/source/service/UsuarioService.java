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

        if(usuarioRepository.buscarPorEmail(usuario.getEmail().address()).isPresent()) throw new EmailException("Email já em uso");

        usuarioRepository.adicionar(usuario);
    }

    public Usuario buscarUsuarioPorId(long id) {
        return usuarioRepository.buscarPorId(id).orElseThrow( () -> new UsuarioException("Usuário não encontrado com o id: " + id));
    }


    public Usuario buscarUsuarioPorEmail(String email) {
        return usuarioRepository.buscarPorEmail(email).orElseThrow( () -> new UsuarioException("Usuário não encontrado com o email: " + email));
    }

    public void deletarPorId(long id) {
        if(usuarioRepository.buscarPorId(id).isPresent()) throw new UsuarioException("Usuário não existe com o id: " + id);

        usuarioRepository.deletarPorId(id);
    }

    public void deletarPorEmail(String email) {
        if(usuarioRepository.buscarPorEmail(email).isPresent()) throw new UsuarioException("Usuário não existe com o email: " + email);

        usuarioRepository.deletarPorEmail(email);

    }
}
