package com.aeso.source.dto.curriculo;


import com.aeso.source.model.curriculo.enumerator.Escolaridade;

public record CurriculoAdicionarRequest(long idUsuario, String formacao, String descricao, Escolaridade escolaridade){
}