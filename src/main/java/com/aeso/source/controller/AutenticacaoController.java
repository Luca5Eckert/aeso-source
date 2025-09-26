package com.aeso.source.controller;

import com.aeso.source.dto.autenticacao.UsuarioLoginRequest;
import com.aeso.source.dto.autenticacao.UsuarioCadastrarRequest;
import com.aeso.source.dto.autenticacao.UsuarioLoginResponse;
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

    public UsuarioLoginResponse login(UsuarioLoginRequest usuarioAutenticarRequest){
        var usuarioDetalhes =  autenticacaoService.login(usuarioAutenticarRequest.email(), usuarioAutenticarRequest.senha());
        return autenticacaoMapper.toResponse(usuarioDetalhes);
    }

    public void cadastrar(UsuarioCadastrarRequest usuarioCadastrarRequest){
        var usuario = autenticacaoMapper.toEntity(usuarioCadastrarRequest);
        autenticacaoService.cadastrar(usuario);
    }

}
