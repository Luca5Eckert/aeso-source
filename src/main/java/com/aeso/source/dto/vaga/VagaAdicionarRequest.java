package com.aeso.source.dto.vaga;

import com.aeso.source.model.tag.Tag;
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public record VagaAdicionarRequest(
        long id,
        String titulo,
        String descricao,
        Date abertaAte,
        long empresaID,
        ModeloDeTrabalho modeloDeTrabalho,
        TipoVaga tipoVaga,
        long idAdicionou,
        List<String> requisitos

){}
