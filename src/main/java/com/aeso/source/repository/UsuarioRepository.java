package com.aeso.source.repository;

import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.valueobject.Email;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {

    //contrato com o repositorio para adicionar usuario
    void adicionar(Usuario usuario);

    Optional<Usuario> buscarPorEmail(String email);

    Optional<Usuario> buscarPorId(long id);

    void deletarPorEmail(String email);

    void deletarPorId(long id);

    void atualizar(Usuario usuario);

    List<Usuario> buscarUsuarios();

    void associarEmpresa(long usuarioId, long empresaId);

    Optional<Usuario> buscarPorCpf(String value);
}
