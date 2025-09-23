package com.aeso.source.infrastructure.autenticacao;

import com.aeso.source.model.usuario.exception.UsuarioException;
import com.aeso.source.repository.UsuarioRepository;

public class UsuarioDetalhesService {

    public final UsuarioRepository usuarioRepository;

    public UsuarioDetalhesService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioDetalhes carregarUsuarioDetalhes(String email){
        var usuario = usuarioRepository.buscarPorEmail(email).orElseThrow(() -> new UsuarioException("Credenciais invalidas"));
        return new UsuarioDetalhes(usuario.getId());
    }

}
