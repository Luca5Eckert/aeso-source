package com.aeso.source.controller;

import com.aeso.source.dto.usuario.UsuarioAdicionarRequest;
import com.aeso.source.dto.usuario.UsuarioAtualizarRequest;
import com.aeso.source.dto.usuario.UsuarioResponse;
import com.aeso.source.service.usuario.UsuarioService;
import com.aeso.source.service.usuario.mapper.UsuarioMapper;

import java.util.List;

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

    public UsuarioResponse buscarPorEmail(String email){
        var usuario = usuarioService.buscarUsuarioPorEmail(email);
        return usuarioMapper.toResponse(usuario);
    }

    public void deletarPorId(long id){
        usuarioService.deletarPorId(id);
    }

    public void deletarPorEmail(String email){
        usuarioService.deletarPorEmail(email);
    }

    public UsuarioResponse atualizarUsuario(UsuarioAtualizarRequest usuarioAtualizarRequest) {
        var usuario = usuarioMapper.toEntity(usuarioAtualizarRequest);

        usuarioService.atualizarUsuario(usuario);

        return usuarioMapper.toResponse(usuario);
    }

    public List<UsuarioResponse> pegarUsuarios(){
        var usuarios = usuarioService.buscarUsuarios();
        return usuarios.stream().map(usuarioMapper::toResponse).toList();
    }

    public List<UsuarioResponse> pegarUsuarios(int limit, int offset){
        var usuarios = usuarioService.buscarUsuarios(limit, offset);
        return usuarios.stream().map(usuarioMapper::toResponse).toList();
    }



}
