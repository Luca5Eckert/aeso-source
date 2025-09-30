package com.aeso.source.controller;

import com.aeso.source.dto.candidatura.CandidaturaAdicionarRequest;
import com.aeso.source.dto.candidatura.CandidaturaAlterarStatusRequest;
import com.aeso.source.dto.candidatura.CandidaturaResponse;
import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.service.candidatura.mapper.CandidaturaMapper;
import com.aeso.source.service.candidatura.CandidaturaService;

import java.util.List;
import java.util.stream.Collectors;

public class CandidaturaController {

    private final CandidaturaService candidaturaService;
    private final CandidaturaMapper candidaturaMapper;

    public CandidaturaController(CandidaturaService candidaturaService, CandidaturaMapper candidaturaMapper) {
        this.candidaturaService = candidaturaService;
        this.candidaturaMapper = candidaturaMapper;
    }


    public void adicionar(CandidaturaAdicionarRequest candidaturaAdicionarRequest, long idUsuario){
        candidaturaService.adicionar(candidaturaAdicionarRequest, idUsuario);
    }

    public void remover(long id){
        candidaturaService.remover(id);
    }


    public List<CandidaturaResponse> buscarCandidaturasPorUsuario(long idUsuario){
        var candidaturas = candidaturaService.buscarCandidaturasPorUsuario(idUsuario);
        return candidaturas.stream().map(candidaturaMapper::toResponse).toList();
    }



    public List<VisualizarCandidaturasRelacionadasResponse> pegarCandidaturasPorVaga (long idVaga) {
        return candidaturaService.pegarCandidaturasPorVaga(idVaga);
    }

    public CandidaturaResponse buscarCandidaturaPorId (long idUsuario) {
        var candidatura = candidaturaService.buscarCandidaturaPorId(idUsuario);
        return candidaturaMapper.toResponse(candidatura);
    }



    public List<VisualizarCandidaturasRelacionadasResponse> pegarCandidaturasPorVaga (long idUsuario) {
        var candidaturas = candidaturaService.pegarCandidaturasPorVaga(idUsuario);
        return candidaturas.stream()
                .map(candidaturaMapper::toVisualizarCandidaturasRelacionadasResponse)
                .collect(Collectors.toList());
    }


    public void alterarEstadoCandidatura(CandidaturaAlterarStatusRequest candidaturaAlterarStatusRequest, long idUsuario){
        candidaturaService.alterarEstadoCandidatura(candidaturaAlterarStatusRequest, idUsuario);
    }

}
