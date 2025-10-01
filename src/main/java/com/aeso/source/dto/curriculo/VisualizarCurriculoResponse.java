package com.aeso.source.dto.curriculo;

import br.com.caelum.stella.type.Estado;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.curriculo.enumerator.Escolaridade;
import com.aeso.source.model.usuario.valueobject.Nome;

public record VisualizarCurriculoResponse (long id, String tituloVaga, String nomeUsuario, String formacao, Escolaridade escolaridade, String descricao, EstadoCandidatura estadoCandidatura){

    @Override
    public String toString() {
        return String.format(
                "%s - %s | Formação: %s - Escolaridade: %s | Estado: %s",
                this.nomeUsuario,
                this.tituloVaga,
                this.formacao,
                this.escolaridade,
                this.estadoCandidatura
        );
    }
}
