package com.aeso.source.dto.candidatura;

import java.util.Date;

public record VagaCandidaturaResponse(long id, String titulo, String descricao, Date abertaAte, String empresa) {
}
