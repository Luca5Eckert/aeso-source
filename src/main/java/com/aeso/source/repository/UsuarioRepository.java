package com.aeso.source.repository;

import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.valueobject.Email;

import java.util.Optional;

public interface UsuarioRepository {

    //contrato com o repositorio para adicionar usuario
    void adicionar(Usuario usuario);

    Optional<Usuario> buscarPorEmail(Email email);

    Optional<Usuario> buscarPorId(long id);
}
