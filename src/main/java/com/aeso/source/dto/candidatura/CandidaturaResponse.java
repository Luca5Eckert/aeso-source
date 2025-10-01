package com.aeso.source.dto.candidatura;

import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;

public record CandidaturaResponse(long id, EstadoCandidatura estadoCandidatura, VagaCandidaturaResponse vagaCandidaturaResponse, CurriculoCandidaturaResponse curriculoCandidaturaResponse) {
}
