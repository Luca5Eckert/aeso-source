package com.aeso.source.service.mapper;

import com.aeso.source.dto.UsuarioAdicionarRequest;
import com.aeso.source.model.Usuario;

public class UsuarioMapper {

    //converte dto para entidade
    public Usuario toEntity(UsuarioAdicionarRequest usuarioAdicionarRequest){
        Usuario usuario = new Usuario();
        return usuario;
    }
}
