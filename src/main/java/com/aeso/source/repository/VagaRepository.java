package com.aeso.source.repository;

import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.service.filtro.ConsultaSpecification;

import java.util.List;
import java.util.Optional;

public interface VagaRepository{

    void adicionar(Vaga vaga);
    void deletar(long id);
    Optional<Vaga> buscarPorId(long id);
    List<Vaga> listarVagas();
    List<Vaga>listarVagaPorEmpresa();
    void atualizar(Vaga vaga);

    List<Vaga> pegarVagasComFiltro(ConsultaSpecification consultaSpecification,  long idUsuario);

    List<Vaga> pegarVagasPorRecrutador(long idSessao);

    boolean existeComId(long l);
}
