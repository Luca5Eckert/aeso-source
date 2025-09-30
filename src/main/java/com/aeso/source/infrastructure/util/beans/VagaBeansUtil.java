package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.controller.VagaController;
import com.aeso.source.infrastructure.persistisse.dao.VagaDao;
import com.aeso.source.infrastructure.persistisse.repository.VagaRepositoryAdapter;
import com.aeso.source.repository.VagaRepository;
import com.aeso.source.service.vaga.VagaService;
import com.aeso.source.service.vaga.mapper.VagaMapper;

public class VagaBeansUtil {

    private static final VagaDao VAGA_DAO = new VagaDao();
    private static final VagaRepository VAGA_REPOSITORY = new VagaRepositoryAdapter(VAGA_DAO);
    private static final VagaService VAGA_SERVICE = new VagaService(VAGA_REPOSITORY, EmpresaBeansUtil.buscarEmpresaRepositorio());
    private static final VagaMapper VAGA_MAPPER = new VagaMapper();
    private static final VagaController VAGA_CONTROLLER = new VagaController(VAGA_SERVICE, VAGA_MAPPER);

    public static VagaController pegarVagaController(){
        return VAGA_CONTROLLER;
    }


    public static VagaRepository pegarVagaRepository() {
        return VAGA_REPOSITORY;
    }
}