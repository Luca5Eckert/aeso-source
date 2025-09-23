package com.aeso.source.service.autenticacao;

import com.aeso.source.infrastructure.autenticacao.UsuarioDetalhes;
import com.aeso.source.infrastructure.autenticacao.UsuarioDetalhesService;
import com.aeso.source.exception.AutenticacaoCredenciaisException;
import com.aeso.source.service.usuario.port.PasswordEncoder;

public class AutenticacaoService {

    private final UsuarioDetalhesService usuarioDetalhesService;
    private final PasswordEncoder passwordEncoder;

    public AutenticacaoService(UsuarioDetalhesService usuarioDetalhesService, PasswordEncoder passwordEncoder) {
        this.usuarioDetalhesService = usuarioDetalhesService;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioDetalhes login(String email, String senha) {
        var usuarioDetalhes = usuarioDetalhesService.carregarUsuarioDetalhes(email);

        if(!passwordEncoder.comparar(senha, usuarioDetalhes.senha())) throw new AutenticacaoCredenciaisException("Credenciais Invalidas");

        return usuarioDetalhes;

    }


}
