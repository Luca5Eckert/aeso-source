package com.aeso.source.controller;

import com.aeso.source.dto.autenticacao.UsuarioAutenticacarRequest;
import com.aeso.source.infrastructure.autenticacao.UsuarioDetalhes;
import com.aeso.source.service.autenticacao.AutenticacaoService;

public class AutenticacaoController {

    private final AutenticacaoService autenticacaoService;

    public AutenticacaoController(AutenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }

    public UsuarioDetalhes login(UsuarioAutenticacarRequest usuarioAutenticacarRequest){
        return autenticacaoService.login(usuarioAutenticacarRequest.email(), usuarioAutenticacarRequest.senha());
    }

}
