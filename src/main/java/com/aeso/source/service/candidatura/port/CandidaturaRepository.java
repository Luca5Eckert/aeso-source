package com.aeso.source.service.candidatura.port;

import com.aeso.source.model.candidatura.Candidatura;

import java.util.List;

public interface CandidaturaRepository {
    void adicionar(Candidatura candidatura);

    List<Candidatura> buscarCandidaturasPorIdUsuario(long idUsuario);
}
