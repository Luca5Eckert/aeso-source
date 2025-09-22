package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.infrastructure.persistisse.dao.UsuarioDao;
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.repository.UsuarioRepository;

public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final UsuarioDao usuarioDao;

    public UsuarioRepositoryAdapter(UsuarioDao usuarioDao) {
        this.usuarioDao = usuarioDao;
    }

    //Aplica contrato para adicionar usuario
    //delega tarefa DAO
    @Override
    public void adicionar(Usuario usuario) {
        usuarioDao.adicionar(usuario);
    }
}
