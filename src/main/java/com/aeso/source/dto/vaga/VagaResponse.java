package com.aeso.source.dto.vaga;

import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.tag.Tag;
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;
import com.mysql.cj.x.protobuf.MysqlxDatatypes;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public record VagaResponse(long id,
                           String titulo,
                           String descricao,
                           LocalDateTime dataPublicacao,
                           Date abertaAte,
                           Empresa empresa,
                           ModeloDeTrabalho modeloDeTrabalho,
                           TipoVaga tipoVaga,
                           List<Tag> requisitos,
                           long adicionadoPor,
                           LocalDateTime atualizadoEm){
    public VagaResponse () {
    }

    @Override
    public String toString() {
        return titulo + "    | " + tipoVaga;
    }
}


