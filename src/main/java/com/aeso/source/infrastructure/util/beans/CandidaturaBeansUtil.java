package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.infrastructure.persistisse.dao.CandidaturaDao;
import com.aeso.source.infrastructure.persistisse.repository.CandidaturaRepositoryAdapter;
import com.aeso.source.repository.CandidaturaRepository;
import com.aeso.source.service.candidatura.CandidaturaService;
import com.aeso.source.service.candidatura.mapper.CandidaturaMapper;

public class CandidaturaBeansUtil {

    private final static CandidaturaDao CANDIDATURA_DAO = new CandidaturaDao();
    private final static CandidaturaRepository CANDIDATURA_REPOSITORY = new CandidaturaRepositoryAdapter(CANDIDATURA_DAO);
    private final static CandidaturaService CANDIDATURA_SERVICE = new CandidaturaService(CANDIDATURA_REPOSITORY, VagaBeansUtil.pegarVagaRepository(), CurriculoBeansUtil.pegarInstanciaDeCurriculoRepository(), EmpresaBeansUtil.buscarEmpresaRepositorio());
    private final static CandidaturaMapper CANDIDATURA_MAPPER = new CandidaturaMapper();
    private final static CandidaturaController CANDIDATURA_CONTROLLER = new CandidaturaController(CANDIDATURA_SERVICE, CANDIDATURA_MAPPER);


    public static CandidaturaController pegarInstanciaDeCandidaturaController(){
        return CANDIDATURA_CONTROLLER;
    }

}
