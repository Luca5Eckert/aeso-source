package com.aeso.source.dto.vaga;

import com.aeso.source.model.tag.Tag;
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;

import java.util.Date;
import java.util.List;

public record VagaAtualizarRequest(
        long id,
        String titulo,
        String descricao,
        Date abertaAte,
        ModeloDeTrabalho modeloDeTrabalho,
        TipoVaga tipoVaga,
        List<String> requisitos
) {
}