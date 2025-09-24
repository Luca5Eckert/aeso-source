package com.aeso.source.service.mapper;

import com.aeso.source.dto.vaga.VagaAdicionarRequest;
import com.aeso.source.dto.vaga.VagaResponse;
import com.aeso.source.model.empresa.Empresa;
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
        vaga.setRequisitos(vagaAdicionarRequest.requisitos());

        return vaga;
    }

    public VagaResponse toResponse(Vaga vaga){
        return new VagaResponse(vaga.getId(), vaga.getTitulo(), vaga.getDescricao(), vaga.getDataPublicacao(), vaga.getAbertaAte(), vaga.getEmpresa(), vaga.getModeloDeTrabalho(), vaga.getTipoVaga(), vaga.getRequisitos(), vaga.getAdicionadoPor(), vaga.getAtualizadoEm());
    }
}
