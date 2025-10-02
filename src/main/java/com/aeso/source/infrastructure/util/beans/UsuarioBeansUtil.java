package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.infrastructure.persistisse.dao.UsuarioDao;
import com.aeso.source.infrastructure.persistisse.repository.UsuarioRepositoryAdapter;
import com.aeso.source.repository.UsuarioRepository;
import com.aeso.source.service.usuario.UsuarioService;
import com.aeso.source.service.usuario.mapper.UsuarioMapper;

public class UsuarioBeansUtil {

    private final static UsuarioDao USUARIO_DAO = new UsuarioDao();
    private final static UsuarioRepository USUARIO_REPOSITORY = new UsuarioRepositoryAdapter(USUARIO_DAO);
    private static final UsuarioService USUARIO_SERVICE = new UsuarioService(USUARIO_REPOSITORY, ComponentesBeansUtil.pegarPasswordEncoder());
    private static final UsuarioMapper USUARIO_MAPPER = new UsuarioMapper();
    private static final UsuarioController USUARIO_CONTROLLER = new UsuarioController(USUARIO_SERVICE, USUARIO_MAPPER);

    public static UsuarioRepository pegarUsuarioRepositorio(){
        return USUARIO_REPOSITORY;
    }

    public static UsuarioController pegarInstanciaUsuarioController() {
        return USUARIO_CONTROLLER;
    }
}
