package com.aeso.source.service.vaga.mapper;

import com.aeso.source.dto.vaga.VagaAdicionarRequest;
import com.aeso.source.dto.vaga.VagaAtualizarRequest;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.dto.vaga.VizualizarVagasRelacionadasResponse;
import com.aeso.source.dto.vaga.*;
import com.aeso.source.model.tag.Tag;
import com.aeso.source.model.vaga.Vaga;

import java.time.LocalDateTime;

public class VagaMapper {

    public Vaga toEntity(VagaAdicionarRequest vagaAdicionarRequest){
        if ( vagaAdicionarRequest == null){
            return null;
        }

        Vaga vaga = new Vaga();

        vaga.setTitulo(vagaAdicionarRequest.titulo());
        vaga.setDescricao(vagaAdicionarRequest.descricao());
        vaga.setDataPublicacao(LocalDateTime.now());
        vaga.setAbertaAte(vagaAdicionarRequest.abertaAte());
        vaga.setModeloDeTrabalho(vagaAdicionarRequest.modeloDeTrabalho());
        vaga.setTipoVaga(vagaAdicionarRequest.tipoVaga());
        vaga.setAdicionadoPor(vagaAdicionarRequest.idAdicionou());
        vaga.setRequisitos(vagaAdicionarRequest.requisitos().stream().map(Tag::new).toList());

        return vaga;
    }

    public Vaga toEntity(VagaAtualizarRequest vagaAtualizarRequest){
        if ( vagaAtualizarRequest == null){
            return null;
        }

        Vaga vaga = new Vaga();

        vaga.setId(vagaAtualizarRequest.id());
        vaga.setTitulo(vagaAtualizarRequest.titulo());
        vaga.setDescricao(vagaAtualizarRequest.descricao());
        vaga.setAbertaAte(vagaAtualizarRequest.abertaAte());
        vaga.setModeloDeTrabalho(vagaAtualizarRequest.modeloDeTrabalho());
        vaga.setTipoVaga(vagaAtualizarRequest.tipoVaga());
        vaga.setRequisitos(vagaAtualizarRequest.requisitos().stream().map(Tag::new).toList());
        vaga.setAtualizadoEm(LocalDateTime.now());


        return vaga;
    }


    public VagaResponse toResponse(Vaga vaga){
        return new VagaResponse(vaga.getId(), vaga.getTitulo(), vaga.getDescricao(), vaga.getDataPublicacao(), vaga.getAbertaAte(), vaga.getEmpresa(), vaga.getModeloDeTrabalho(), vaga.getTipoVaga(), vaga.getRequisitos(), vaga.getAdicionadoPor(), vaga.getAtualizadoEm());
    }

    public VizualizarVagasRelacionadasResponse toVizualizarVagasRelacionadasResponse(Vaga vaga) {
        return new VizualizarVagasRelacionadasResponse(vaga.getId(), vaga.getTitulo(), vaga.getEmpresa().getNome().value());
    }

    public VagaListarResponse toListarResponse(Vaga vaga) {
        return new VagaListarResponse(vaga.getId(), vaga.getTitulo(), vaga.getEmpresa().getNome().value());
    }

}