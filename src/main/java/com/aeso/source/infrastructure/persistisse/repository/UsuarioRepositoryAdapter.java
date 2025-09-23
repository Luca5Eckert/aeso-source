package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.infrastructure.persistisse.dao.UsuarioDao;
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.repository.UsuarioRepository;

import java.util.Optional;

public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final UsuarioDao usuarioDao;

    public UsuarioRepositoryAdapter(UsuarioDao usuarioDao) {
        this.usuarioDao = usuarioDao;
    }

    @Override
    public void adicionar(Usuario usuario) {
        usuarioDao.adicionar(usuario);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return Optional.empty();
    }

    @Override
    public Optional<Usuario> buscarPorId(long id) {
        return Optional.empty();
    }

    @Override
    public void deletarPorEmail(String email) {

    }

    @Override
    public void deletarPorId(long id) {

    }

    @Override
    public void atualizar(Usuario usuario) {

    }
}
