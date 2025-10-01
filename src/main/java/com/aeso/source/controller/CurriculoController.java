package com.aeso.source.controller;

import com.aeso.source.dto.curriculo.CurriculoAdicionarRequest;
import com.aeso.source.dto.curriculo.CurriculoAtualizarRequest;
import com.aeso.source.dto.curriculo.CurriculoResponse;
import com.aeso.source.dto.curriculo.VisualizarCurriculoResponse;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.service.curriculo.CurriculoService;
import com.aeso.source.service.curriculo.mapper.CurriculoMapper;

import java.util.List;


public class CurriculoController {

    private final CurriculoService curriculoService;
    private final CurriculoMapper curriculoMapper;

    public CurriculoController(CurriculoService curriculoService, CurriculoMapper curriculomapper) {
        this.curriculoService = curriculoService;
        this.curriculoMapper = curriculomapper;
    }

    public void adicionarCurriculo(CurriculoAdicionarRequest curriculoAdicionarRequest){
        var curriculo = curriculoMapper.toEntity(curriculoAdicionarRequest);
        curriculoService.adicionarCurriculo(curriculo);
    }

    public CurriculoResponse buscarCurriculoPorId(long id){
        var curriculo = curriculoService.buscarCurriculoPorId(id);
        return curriculoMapper.toResponse(curriculo);
    }

    public List<CurriculoResponse> buscarCurriculoPorEmail(String email){
        var curriculos = curriculoService.buscarCurriculoPorEmail(email);
        return curriculos.stream().map(curriculoMapper::toResponse).toList();
    }

    public void deletarPorId(long id){
        curriculoService.deletarPorId(id);
    }

    public CurriculoResponse atualizarCurriculo(CurriculoAtualizarRequest curriculoAtualizarRequest){
        var curriculo = curriculoMapper.toEntity(curriculoAtualizarRequest);

        curriculoService.atualizarCurriculo(curriculo);

        return curriculoMapper.toResponse(curriculo);
    }

    public List<VisualizarCurriculoResponse> pegarCurriculo(long idCurriculo){
        return curriculoService.pegarCurriculoPorCandidatura(idCurriculo);
    }

    public List<CurriculoResponse> pegarCurriculoIdUsuario(long usuario_id){
        var curriculo = curriculoService.pegarCurriculoIdUsuario(usuario_id);
        return curriculo.stream().map(curriculoMapper::toResponse).toList();
    }

}