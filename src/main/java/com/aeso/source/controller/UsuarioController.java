package com.aeso.source.controller;

import com.aeso.source.dto.usuario.UsuarioAdicionarRequest;
import com.aeso.source.dto.usuario.UsuarioResponse;
import com.aeso.source.service.UsuarioService;
import com.aeso.source.service.mapper.UsuarioMapper;

public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;

    public UsuarioController(UsuarioService usuarioService, UsuarioMapper usuarioMapper) {
        this.usuarioService = usuarioService;
        this.usuarioMapper = usuarioMapper;
    }

    public void adicionar(UsuarioAdicionarRequest usuarioAdicionarRequest) {
        var usuario = usuarioMapper.toEntity(usuarioAdicionarRequest);
        usuarioService.adicionarUsuario(usuario);
    }

    public UsuarioResponse buscarUsuarioPorId(long id){
        var usuario = usuarioService.buscarUsuarioPorId(id);
        return usuarioMapper.toResponse(usuario);
    }


}
