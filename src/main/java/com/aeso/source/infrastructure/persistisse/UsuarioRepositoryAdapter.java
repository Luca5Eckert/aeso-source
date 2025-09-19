package com.aeso.source.infrastructure.persistisse;

import com.aeso.source.infrastructure.dao.UsuarioDao;
import com.aeso.source.model.Usuario;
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
