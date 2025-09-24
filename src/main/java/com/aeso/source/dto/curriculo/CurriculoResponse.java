package com.aeso.source.dto.curriculo;

import com.aeso.source.model.curriculo.enumerator.Escolaridade;
import com.aeso.source.model.usuario.Usuario;

public record CurriculoResponse(String formacao, String descricao, Escolaridade escolaridade, long usuario_id) {
}