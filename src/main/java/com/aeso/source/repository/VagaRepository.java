package com.aeso.source.repository;

import com.aeso.source.model.vaga.Vaga;

import java.util.List;
import java.util.Optional;

public interface VagaRepository{

    void adicionar(Vaga vaga);
    void deletar(long id);
    Optional<Vaga> buscarPorId(long id);
    List<Vaga>pegarVagas();
    void atualizar(Vaga vaga);

}
