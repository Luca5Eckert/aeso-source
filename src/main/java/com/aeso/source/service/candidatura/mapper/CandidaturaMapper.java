package com.aeso.source.service.candidatura.mapper;

import com.aeso.source.dto.candidatura.CandidaturaAdicionarRequest;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;

public class CandidaturaMapper {
    public Candidatura toEntity(CandidaturaAdicionarRequest candidaturaAdicionarRequest) {
        return new Candidatura(candidaturaAdicionarRequest.idCurriculo(), candidaturaAdicionarRequest.idVaga(), EstadoCandidatura.EM_ENVIO);
    }

}
