package com.aeso.source.service.vaga.port;

import com.aeso.source.model.vaga.Vaga;

import java.util.Optional;

public interface VagaRepository {
    Optional<Vaga> buscarPorId(long l);
}
