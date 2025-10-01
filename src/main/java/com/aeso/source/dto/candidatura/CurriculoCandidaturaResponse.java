package com.aeso.source.dto.candidatura;

import com.aeso.source.model.curriculo.enumerator.Escolaridade;

public record CurriculoCandidaturaResponse(long id, Escolaridade escolaridade, long idUSuario, String nomeUsuario) {
}
