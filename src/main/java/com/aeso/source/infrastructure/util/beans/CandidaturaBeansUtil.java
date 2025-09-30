package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.controller.CandidaturaController;
import com.aeso.source.infrastructure.persistisse.dao.CandidaturaDao;
import com.aeso.source.infrastructure.persistisse.repository.CandidaturaRepositoryAdapter;
import com.aeso.source.repository.CandidaturaRepository;
import com.aeso.source.service.candidatura.CandidaturaService;
import com.aeso.source.service.candidatura.mapper.CandidaturaMapper;

public class CandidaturaBeansUtil {

    private static final CandidaturaDao CANDIDATURA_DAO = new CandidaturaDao();
    private static final CandidaturaRepository CANDIDATURA_REPOSITORY = new CandidaturaRepositoryAdapter(CANDIDATURA_DAO);
    private static final CandidaturaService CANDIDATURA_SERVICE = new CandidaturaService(CANDIDATURA_REPOSITORY, VagaBeansUtil.pegarVagaRepository(), CurriculoBeansUtil.pegarCurriculoRepository(), EmpresaBeansUtil.pegarEmpresaRepository());
    private static final CandidaturaMapper CANDIDATURA_MAPPER = new CandidaturaMapper();
    private static final CandidaturaController CANDIDATURA_CONTROLLER = new CandidaturaController(CANDIDATURA_SERVICE, CANDIDATURA_MAPPER);

    public static CandidaturaController pegarCandidaturaController(){
        return CANDIDATURA_CONTROLLER;
    }


}
