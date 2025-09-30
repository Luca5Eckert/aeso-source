package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.controller.CurriculoController;
import com.aeso.source.infrastructure.persistisse.dao.CurriculoDao;
import com.aeso.source.infrastructure.persistisse.repository.CurriculoRepositoryAdapter;
import com.aeso.source.repository.CurriculoRepository;
import com.aeso.source.service.curriculo.CurriculoService;
import com.aeso.source.service.curriculo.mapper.CurriculoMapper;

public class CurriculoBeansUtil {

    private static final CurriculoDao CURRICULO_DAO = new CurriculoDao();
    private static final CurriculoRepository CURRICULO_REPOSITORY = new CurriculoRepositoryAdapter(CURRICULO_DAO);
    private static final CurriculoService CURRICULO_SERVICE = new CurriculoService(CURRICULO_REPOSITORY);
    private static final CurriculoMapper CURRICULO_MAPPER = new CurriculoMapper();
    private static final CurriculoController CURRICULO_CONTROLLER = new CurriculoController(CURRICULO_SERVICE, CURRICULO_MAPPER);

    public static CurriculoController pegarCurriculoController(){
        return CURRICULO_CONTROLLER;
    }


    public static CurriculoRepository pegarInstanciaDeCurriculoRepository() {
        return CURRICULO_REPOSITORY;
    }
}
