package com.aeso.source.controller;

import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.dto.candidatura.CandidaturaResponse;
import com.aeso.source.dto.vaga.VagaAdicionarRequest;
import com.aeso.source.dto.vaga.VagaAtualizarRequest;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.dto.candidatura.CandidaturaResponse;
import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.dto.vaga.*;
import com.aeso.source.dto.vaga.VizualizarVagasRelacionadasResponse;
import com.aeso.source.service.vaga.VagaService;
import com.aeso.source.service.vaga.mapper.VagaMapper;

import java.util.List;
import java.util.stream.Collectors;

public class VagaController {
    private final VagaService vagaService;
    private final VagaMapper vagaMapper;

    public VagaController(VagaService vagaService, VagaMapper vagaMapper) {
        this.vagaService = vagaService;
        this.vagaMapper = vagaMapper;
    }

    public void adicionarVaga(VagaAdicionarRequest vagaAdicionarRequest) {
        var vaga = vagaMapper.toEntity(vagaAdicionarRequest);
        vagaService.adicionarVaga(vaga, vagaAdicionarRequest.empresaID());
    }

    public VagaResponse buscarVagaPorId(long id) {
        var vaga = vagaService.buscarVagaPorId(id);
        return vagaMapper.toResponse(vaga);
    }

    public void deletarVaga(long id) {
        vagaService.deletarPorId(id);
    }


    public VagaResponse atualizarVaga (VagaAtualizarRequest vagaAtualizarRequest) {
        var vaga = vagaMapper.toEntity(vagaAtualizarRequest);
        vagaService.atualizarVaga(vaga);
        return vagaMapper.toResponse(vaga);
    }


    public List<VagaResponse> pegarVagas() {
        var vagas = vagaService.listarVaga();

        return vagas.stream()
                .map(vagaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<VagaResponse> pegarVagaPorEmpresa() {
        var vagas = vagaService.listaVagaPorEmpresa();
        return vagas.stream().map(vagaMapper::toResponse).toList();
    }


    public List<VagaListarResponse> pegarVagasComFiltro(Filtro filtro,long idUsuario) {
        var vagas = vagaService.pegarVagasComFiltro(filtro, idUsuario);
        return vagas.stream().map(vagaMapper::toListarResponse).toList();
    }

    public List<VizualizarVagasRelacionadasResponse> pegarVagasPorRecrutador(long idSessao) {
        var vagas = vagaService.pegarVagasPorRecrutador(idSessao);
        return vagas.stream()
                .map(vagaMapper::toVizualizarVagasRelacionadasResponse)
                .collect(Collectors.toList());
    }

}