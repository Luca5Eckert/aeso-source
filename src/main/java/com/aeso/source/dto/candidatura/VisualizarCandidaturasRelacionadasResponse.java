package com.aeso.source.dto.candidatura;

import com.aeso.source.model.curriculo.enumerator.Escolaridade;

public record   VisualizarCandidaturasRelacionadasResponse (long id, String nomeCandidato, Escolaridade escolaridade) {
}
