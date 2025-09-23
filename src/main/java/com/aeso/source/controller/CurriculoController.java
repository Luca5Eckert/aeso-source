package com.aeso.source.controller;

import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.service.CurriculoService;

import java.util.List;
import java.util.Optional;

public class CurriculoController {

    private final CurriculoService curriculoService;

    public CurriculoController() {
        this.curriculoService = new CurriculoService();
    }

    public void criarCurriculo(Curriculo curriculo) {
        curriculoService.criarCurriculo(curriculo);
    }

    public Optional<Curriculo> buscarCurriculoPorId(long id) {
        return curriculoService.buscarCurriculoPorId(id);
    }

    public List<Curriculo> buscarTodosCurriculos(){
        return curriculoService.buscarTodosCurriculos();
    }

    public void atualizarCurriculo(Curriculo curriculo) {
        curriculoService.atualizarCurriculo(curriculo);
    }

    public void deletarCurriculo(long id) {
    }

}
