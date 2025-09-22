package com.aeso.source.repository;

import com.aeso.source.model.usuario.Usuario;

public interface UsuarioRepository {

    //contrato com o repositorio para adicionar usuario
    void adicionar(Usuario usuario);
}
