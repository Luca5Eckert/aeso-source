package com.aeso.source.service.curriculo.port;

import com.aeso.source.model.curriculo.Curriculo;

import java.util.Optional;

public interface CurriculoRepository {
    Optional<Curriculo> buscarPorId(long l);
}
