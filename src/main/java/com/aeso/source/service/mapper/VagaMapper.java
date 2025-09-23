package com.aeso.source.service.mapper;

import com.aeso.source.dto.vaga.VagaAdicionarRequest;
import com.aeso.source.model.vaga.Vaga;

public class VagaMapper {

    public Vaga toEntity(VagaAdicionarRequest vagaAdicionarRequest){
        Vaga vaga = new Vaga();
        return vaga;
    }
}
