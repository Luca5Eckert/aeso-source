package com.aeso.source.dto.candidatura;

import java.util.Date;

public record VagaCandidaturaResponse(long id, String nome, String descricao, Date abertaAte, String empresa) {
}
