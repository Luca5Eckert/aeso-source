package com.aeso.source.dto.curriculo;

import com.aeso.source.model.curriculo.enumerator.Escolaridade;

    public record CurriculoAtualizarRequest(long id, String formacao, String descricao, Escolaridade escolaridade, long idUsuario) {

    }
