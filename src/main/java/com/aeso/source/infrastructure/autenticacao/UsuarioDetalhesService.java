package com.aeso.source.infrastructure.autenticacao;

import com.aeso.source.repository.UsuarioRepository;
import com.aeso.source.exception.AutenticacaoCredenciaisException;

public class UsuarioDetalhesService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetalhesService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioDetalhes carregarUsuarioDetalhes(String email){
        var usuario = usuarioRepository.buscarPorEmail(email).orElseThrow(() -> new AutenticacaoCredenciaisException("Credenciais inválidas"));
        return new UsuarioDetalhes(usuario.getId(), usuario.getSenha(), usuario.getTipo());
    }

}
