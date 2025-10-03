package com.aeso.source.service.curriculo.mapper;

import com.aeso.source.dto.curriculo.CurriculoAdicionarRequest;
import com.aeso.source.dto.curriculo.CurriculoAtualizarRequest;
import com.aeso.source.dto.curriculo.CurriculoResponse;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.usuario.Usuario;

public class CurriculoMapper {

    public Curriculo toEntity(CurriculoAdicionarRequest curriculoAdicionarRequest){
        Curriculo curriculo = new Curriculo();

        curriculo.setUsuario(new Usuario(curriculoAdicionarRequest.idUsuario()));
        curriculo.setFormacao(curriculoAdicionarRequest.formacao());
        curriculo.setEscolaridade(curriculoAdicionarRequest.escolaridade());
        curriculo.setDescricao(curriculoAdicionarRequest.descricao());

        return curriculo;
    }

    public Curriculo toEntity(CurriculoAtualizarRequest curriculoAtualizarRequest) {
        Curriculo curriculo = new Curriculo();

        curriculo.setId(curriculoAtualizarRequest.id());
        curriculo.setFormacao(curriculoAtualizarRequest.formacao());
        curriculo.setEscolaridade(curriculoAtualizarRequest.escolaridade());
        curriculo.setDescricao(curriculoAtualizarRequest.descricao());
        curriculo.setUsuario(new Usuario(curriculoAtualizarRequest.idUsuario()));

        return curriculo;
    }

    public CurriculoResponse toResponse(Curriculo curriculo){
        return new CurriculoResponse(curriculo.getId(), curriculo.getFormacao(), curriculo.getDescricao(), curriculo.getEscolaridade(), curriculo.getUsuario().getId());
    }




}
