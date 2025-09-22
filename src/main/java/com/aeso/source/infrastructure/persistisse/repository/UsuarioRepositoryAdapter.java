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
    public Optional<Usuario> buscarPorEmail(Email email) {
        return Optional.empty();
    }
}
