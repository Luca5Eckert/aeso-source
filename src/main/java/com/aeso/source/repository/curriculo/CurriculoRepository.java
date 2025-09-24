package com.aeso.source.repository.curriculo;

import com.aeso.source.model.curriculo.Curriculo;
import java.util.List;
import java.util.Optional;

public interface CurriculoRepository {

    void adicionar(Curriculo curriculo);

    Optional<Curriculo> buscarPorId(long id);

    List<Curriculo> buscarTodos();

    void atualizar(Curriculo curriculo);

    void deletar(long id);

    void criar(Curriculo curriculo);

    Optional<Curriculo> buscarPorEmail(String email);

    List<Curriculo> buscarCurriculoIdUsuario( long usuario_id);

}