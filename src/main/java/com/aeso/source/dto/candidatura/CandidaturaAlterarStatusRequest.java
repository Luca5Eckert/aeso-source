package com.aeso.source.dto.candidatura;

import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;

public record CandidaturaAlterarStatusRequest(long id, EstadoCandidatura estadoCandidatura) {
}
