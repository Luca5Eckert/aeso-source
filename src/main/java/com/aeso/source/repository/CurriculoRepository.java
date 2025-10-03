package com.aeso.source.repository;

import com.aeso.source.dto.curriculo.VisualizarCurriculoResponse;
import com.aeso.source.model.curriculo.Curriculo;
import java.util.List;
import java.util.Optional;

public interface CurriculoRepository {

    void adicionar(Curriculo curriculo);

    Optional<Curriculo> buscarPorId(long id);

    List<Curriculo> buscarTodos();

    void atualizar(Curriculo curriculo);

    void deletar(long id);

    List<Curriculo> buscarPorEmail(String email);

    List<Curriculo> buscarCurriculoIdUsuario( long usuario_id);

    Optional<VisualizarCurriculoResponse> pegarCurriculoPorCandidatura(long idCandidatura);

     boolean curriculoPertenceAoUsuario(long curriculoId, long usuarioId);

}