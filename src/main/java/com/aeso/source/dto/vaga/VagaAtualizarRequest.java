package com.aeso.source.dto.vaga;

import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;

import java.util.Date;

public record VagaAtualizarRequest(
        long id,
        String titulo,
        String descricao,
        Date abertaAte,
        long empresaID,
        ModeloDeTrabalho modeloDeTrabalho,
        TipoVaga tipoVaga
) {
}