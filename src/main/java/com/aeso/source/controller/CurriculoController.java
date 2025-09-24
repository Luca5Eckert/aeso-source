package com.aeso.source.controller;

import com.aeso.source.dto.curriculo.CurriculoAdicionarRequest;
import com.aeso.source.dto.curriculo.CurriculoAtualizarRequest;
import com.aeso.source.dto.curriculo.CurriculoResponse;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.service.curriculo.CurriculoService;
import com.aeso.source.service.curriculo.mapper.CurriculoMapper;


public class CurriculoController {

    private final CurriculoService curriculoService;
    private final CurriculoMapper curriculomapper;

    public CurriculoController(CurriculoService curriculoService, CurriculoMapper curriculomapper) {
        this.curriculoService = curriculoService;
        this.curriculomapper = curriculomapper;
    }


    public void adicionarCurriculo(CurriculoAdicionarRequest curriculoAdicionarRequest){
        var curriculo = curriculomapper.toEntity(curriculoAdicionarRequest);
        curriculoService.adicionarCurriculo(curriculo);
    }

    public CurriculoResponse buscarCurriculoPorId(long id){
        var curriculo = curriculoService.buscarCurriculoPorId(id);
        return curriculomapper.toResponse((Curriculo) curriculo);
    }

    public CurriculoResponse buscarCurriculoPorEmail(String email){
        var curriculo = curriculoService.buscarCurriculoPorEmail(email);
        return curriculomapper.toResponse((Curriculo) curriculo);
    }

    public void deletarPorId(long id){
        curriculoService.deletarPorId(id);
    }

    public void deletarPorEmail(String email){
        curriculoService.deletarPorEmail(email);
    }

    public CurriculoResponse atualizarCurriculo(CurriculoAtualizarRequest curriculoAtualizarRequest){
        var curriculo = curriculomapper.toEntity(curriculoAtualizarRequest);

        curriculoService.atualizarCurriculo(curriculo);

        return curriculomapper.toResponse(curriculo);
    }

}