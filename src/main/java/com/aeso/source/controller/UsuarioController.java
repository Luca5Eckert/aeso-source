package com.aeso.source.controller;

import com.aeso.source.dto.UsuarioAdicionarRequest;
import com.aeso.source.service.UsuarioService;
import com.aeso.source.service.mapper.UsuarioMapper;

public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;

    public UsuarioController(UsuarioService usuarioService, UsuarioMapper usuarioMapper) {
        this.usuarioService = usuarioService;
        this.usuarioMapper = usuarioMapper;
    }


    //Converte o dto para entidade
    //delega para service adicionar usuario
    public void adicionarUsuario(UsuarioAdicionarRequest usuarioAdicionarRequest) {
        var usuario = usuarioMapper.toEntity(usuarioAdicionarRequest);
        usuarioService.adicionarUsuario(usuario);
    }

}
