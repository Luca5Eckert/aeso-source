package com.aeso.source.controller;

import com.aeso.source.dto.autenticacao.UsuarioAutenticarRequest;
import com.aeso.source.dto.autenticacao.UsuarioRegistrarRequest;
import com.aeso.source.infrastructure.autenticacao.UsuarioDetalhes;
import com.aeso.source.service.autenticacao.AutenticacaoService;
import com.aeso.source.service.autenticacao.mapper.AutenticacaoMapper;

public class AutenticacaoController {

    private final AutenticacaoService autenticacaoService;
    private final AutenticacaoMapper autenticacaoMapper;

    public AutenticacaoController(AutenticacaoService autenticacaoService, AutenticacaoMapper autenticacaoMapper) {
        this.autenticacaoService = autenticacaoService;
        this.autenticacaoMapper = autenticacaoMapper;
    }

    public UsuarioDetalhes login(UsuarioAutenticarRequest usuarioAutenticarRequest){
        return autenticacaoService.login(usuarioAutenticarRequest.email(), usuarioAutenticarRequest.senha());
    }

    public void cadastrar(UsuarioRegistrarRequest usuarioRegistrarRequest){
        var usuario = autenticacaoMapper.toEntity(usuarioRegistrarRequest);
        autenticacaoService.cadastrar(usuario);
    }

}
