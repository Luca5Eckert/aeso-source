package com.aeso.source.controller;

import com.aeso.source.dto.vaga.VagaAdicionarRequest;
import com.aeso.source.service.vaga.VagaService;
import com.aeso.source.service.vaga.mapper.VagaMapper;

public class VagaController {
    private final VagaService vagaService;
    private  final VagaMapper vagaMapper;

    public VagaController(VagaService vagaService, VagaMapper vagaMapper) {
        this.vagaService = vagaService;
        this.vagaMapper = vagaMapper;
    }

    public  void  adicionarVaga(VagaAdicionarRequest vagaAdicionarRequest){
        var vaga = vagaMapper.toEntity(vagaAdicionarRequest);
        try {
            vagaService.adicionarVaga(vaga, vagaAdicionarRequest.empresaID());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
