package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.infrastructure.persistisse.dao.UsuarioDao;
import com.aeso.source.infrastructure.persistisse.repository.UsuarioRepositoryAdapter;
import com.aeso.source.repository.UsuarioRepository;

public class UsuarioBeansUtil {

    private final static UsuarioDao USUARIO_DAO = new UsuarioDao();
    private final static UsuarioRepository USUARIO_REPOSITORY = new UsuarioRepositoryAdapter(USUARIO_DAO);

    public static UsuarioRepository pegarUsuarioRepositorio(){
        return USUARIO_REPOSITORY;
    }
}
