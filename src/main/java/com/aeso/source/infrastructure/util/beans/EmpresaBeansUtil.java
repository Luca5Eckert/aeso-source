package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.controller.EmpresaController;
import com.aeso.source.infrastructure.persistisse.dao.EmpresaDao;
import com.aeso.source.infrastructure.persistisse.repository.EmpresaRepositoryAdapter;
import com.aeso.source.repository.EmpresaRepository;
import com.aeso.source.repository.UsuarioRepository;
import com.aeso.source.service.empresa.EmpresaService;
import com.aeso.source.service.empresa.mapper.EmpresaMapper;

public class EmpresaBeansUtil {

    private static final EmpresaDao EMPRESA_DAO = new EmpresaDao();
    private static final EmpresaRepository EMPRESA_REPOSITORY = new EmpresaRepositoryAdapter(EMPRESA_DAO);
    private static final EmpresaService EMPRESA_SERVICE = new EmpresaService(EMPRESA_REPOSITORY);
    private static final EmpresaMapper EMPRESA_MAPPER = new EmpresaMapper();
    private static final EmpresaController EMPRESA_CONTROLLER = new EmpresaController(EMPRESA_SERVICE, EMPRESA_MAPPER);

    public static EmpresaController pegarInstanciaEmpresaController(){
        return EMPRESA_CONTROLLER;
    }

    public static EmpresaRepository buscarEmpresaRepositorio() {return EMPRESA_REPOSITORY;}

    public static EmpresaRepository pegarEmpresaRepository() {
        return EMPRESA_REPOSITORY;
    }
}
