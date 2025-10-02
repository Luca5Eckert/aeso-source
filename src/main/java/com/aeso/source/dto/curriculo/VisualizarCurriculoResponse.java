package com.aeso.source.dto.curriculo;

import br.com.caelum.stella.type.Estado;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.curriculo.enumerator.Escolaridade;
import com.aeso.source.model.usuario.valueobject.Nome;

public record VisualizarCurriculoResponse (long id, String tituloVaga, String nomeUsuario, String formacao, Escolaridade escolaridade, String descricao, EstadoCandidatura estadoCandidatura, long idCandidatura){

}
