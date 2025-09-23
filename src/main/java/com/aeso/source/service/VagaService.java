package com.aeso.source.service;

import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.repository.VagaRepository;

public class VagaService {

    private  final VagaRepository vagaRepository;

    public VagaService( VagaRepository vagaRepository) {
            this.vagaRepository = vagaRepository;
    }

    public void adicionarVaga(Vaga vaga) {
        vagaRepository.adicionar(vaga);
    }
}
