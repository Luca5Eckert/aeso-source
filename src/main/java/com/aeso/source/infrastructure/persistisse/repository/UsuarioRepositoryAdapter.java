package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.infrastructure.persistisse.dao.UsuarioDao;
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.repository.UsuarioRepository;

import java.util.List;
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
        return usuarioDao.buscarPorEmail(email);
    }

    @Override
    public Optional<Usuario> buscarPorId(long id) {
        return usuarioDao.buscarPorId(id);
    }

    @Override
    public void deletarPorEmail(String email) {
        usuarioDao.deletarPorEmail(email);
    }

    @Override
    public void deletarPorId(long id) {
        usuarioDao.deletarPorId(id);
    }

    @Override
    public void atualizar(Usuario usuario) {
        usuarioDao.atualizar(usuario);
    }

    @Override
    public List<Usuario> buscarUsuarios() {
        return usuarioDao.buscarUsuarios();
    }

    @Override
    public void associarEmpresa(long usuarioId, long empresaId) {
        usuarioDao.associarEmpresa(usuarioId, empresaId);
    }

    @Override
    public Optional<Usuario> buscarPorCpf(String cpf) {
        return usuarioDao.buscarPorCpf(cpf);
    }
}
