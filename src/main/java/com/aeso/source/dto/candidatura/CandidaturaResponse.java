package com.aeso.source.dto.candidatura;

import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;

public record CandidaturaResponse(EstadoCandidatura estadoCandidatura, VagaCandidaturaResponse vagaCandidaturaResponse, CurriculoCandidaturaResponse curriculoCandidaturaResponse) {
}
