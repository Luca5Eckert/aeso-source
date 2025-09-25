package com.aeso.source.controller;

import com.aeso.source.dto.candidatura.CandidaturaAdicionarRequest;
import com.aeso.source.service.candidatura.mapper.CandidaturaMapper;
import com.aeso.source.service.candidatura.CandidaturaService;

public class CandidaturaController {

    private final CandidaturaService candidaturaService;
    private final CandidaturaMapper candidaturaMapper;

    public CandidaturaController(CandidaturaService candidaturaService, CandidaturaMapper candidaturaMapper) {
        this.candidaturaService = candidaturaService;
        this.candidaturaMapper = candidaturaMapper;
    }


    public void adicionar(CandidaturaAdicionarRequest candidaturaAdicionarRequest, long idUsuario){
        var candidatura = candidaturaMapper.toEntity(candidaturaAdicionarRequest);
        candidaturaService.adicionar(candidatura);
    }




}
