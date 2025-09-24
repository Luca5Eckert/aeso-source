package com.aeso.source.dto.curriculo;

import com.aeso.source.model.curriculo.enumerator.Escolaridade;

public record CurriculoResponse(String formacao, String descricao, Escolaridade escolaridade) {


}