package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.controller.CurriculoController;
import com.aeso.source.infrastructure.persistisse.dao.CurriculoDao;
import com.aeso.source.infrastructure.persistisse.repository.CurriculoRepositoryAdapter;
import com.aeso.source.repository.CurriculoRepository;
import com.aeso.source.service.curriculo.CurriculoService;
import com.aeso.source.service.curriculo.mapper.CurriculoMapper;

public class CurriculoBeansUtil {

    private final static CurriculoDao CURRICULO_DAO = new CurriculoDao();
    private final static CurriculoRepository CURRICULO_REPOSITORY = new CurriculoRepositoryAdapter(CURRICULO_DAO);
    private final static CurriculoService CURRICULO_SERVICE = new CurriculoService(CURRICULO_REPOSITORY);
    private final static CurriculoMapper CURRICULO_MAPPER = new CurriculoMapper();
    private final static CurriculoController CURRICULO_CONTROLLER = new CurriculoController(CURRICULO_SERVICE, CURRICULO_MAPPER);


    public static CurriculoController pegarInstanciaDeCurriculoController(){
        return CURRICULO_CONTROLLER;
    }

    public static CurriculoRepository pegarInstanciaDeCurriculoRepository() {
        return CURRICULO_REPOSITORY;
    }
}
