package com.aeso.source.repository;

import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.vaga.Vaga;

import java.util.List;
import java.util.Optional;

public interface CandidaturaRepository {
    void adicionar(Candidatura candidatura);

    List<Candidatura> buscarCandidaturasPorIdUsuario(long idUsuario);
    
    Optional<Candidatura> buscarPorId(long id);

    void removerPorId(long id);

    void salvar(Candidatura candidatura);

    boolean verificarSeUsuarioJaTemCandidaturaComVaga(long idVaga, long idUsuario);

    List<VisualizarCandidaturasRelacionadasResponse> pegarCandidaturasPorVaga(long idUsuario);

    void alterarEstadoCandidatura(long id, EstadoCandidatura estadoCandidatura);
}
