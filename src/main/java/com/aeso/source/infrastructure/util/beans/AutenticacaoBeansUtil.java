package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.controller.AutenticacaoController;
import com.aeso.source.infrastructure.autenticacao.UsuarioDetalhesService;
import com.aeso.source.service.autenticacao.AutenticacaoService;
import com.aeso.source.service.autenticacao.mapper.AutenticacaoMapper;

public class AutenticacaoBeansUtil {

    private final static UsuarioDetalhesService USUARIO_DETALHES_SERVICE = new UsuarioDetalhesService(UsuarioBeansUtil.pegarUsuarioRepositorio());
    private final static AutenticacaoService AUTENTICACAO_SERVICE = new AutenticacaoService(USUARIO_DETALHES_SERVICE, ComponentesBeansUtil.pegarPasswordEncoder(), UsuarioBeansUtil.pegarUsuarioRepositorio());
    private final static AutenticacaoMapper AUTENTICACAO_MAPPER = new AutenticacaoMapper();
    private final static AutenticacaoController AUTENTICACAO_CONTROLLER = new AutenticacaoController(AUTENTICACAO_SERVICE, AUTENTICACAO_MAPPER);

    public static AutenticacaoController pegarAutenticacaoController(){
        return AUTENTICACAO_CONTROLLER;
    }
}
