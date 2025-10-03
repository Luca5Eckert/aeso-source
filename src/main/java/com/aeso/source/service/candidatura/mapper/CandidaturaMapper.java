package com.aeso.source.service.candidatura.mapper;

import com.aeso.source.dto.candidatura.CandidaturaResponse;
import com.aeso.source.dto.candidatura.CurriculoCandidaturaResponse;
import com.aeso.source.dto.candidatura.VagaCandidaturaResponse;
import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.vaga.Vaga;

public class CandidaturaMapper {

    public CandidaturaResponse toResponse(Candidatura candidatura) {
        return new CandidaturaResponse(candidatura.getId(), candidatura.getEstadoCandidatura(), toResponseVaga(candidatura.getVaga()), toResponseCandidatura(candidatura.getCurriculo()));
    }

    private CurriculoCandidaturaResponse toResponseCandidatura(Curriculo curriculo) {
        return new CurriculoCandidaturaResponse(curriculo.getId(), curriculo.getEscolaridade(), curriculo.getUsuario().getId(), curriculo.getUsuario().getNome().value());
    }

    private VagaCandidaturaResponse toResponseVaga(Vaga vaga) {
        return new VagaCandidaturaResponse(vaga.getId(), vaga.getTitulo(), vaga.getDescricao(), vaga.getAbertaAte(), vaga.getEmpresa().getNome().value());
    }

    public VisualizarCandidaturasRelacionadasResponse toVisualizarCandidaturasRelacionadasResponse(Candidatura candidatura) {
        return new VisualizarCandidaturasRelacionadasResponse(candidatura.getId(), candidatura.getCurriculo().getUsuario().getNome().value(), candidatura.getCurriculo().getEscolaridade());
    }
}