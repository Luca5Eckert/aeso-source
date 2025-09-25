package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.infrastructure.persistisse.dao.VagaDao;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.repository.VagaRepository;

import java.util.List;
import java.util.Optional;

public class VagaRepositoryAdapter implements VagaRepository {

    private final VagaDao vagaDao;

    public VagaRepositoryAdapter(VagaDao vagaDao) {
        this.vagaDao = vagaDao;
    }

    @Override
    public void adicionar(Vaga vaga){
        vagaDao.adicionar(vaga);
    }

    @Override
    public void deletar(long id) {

    }

    @Override
    public Optional<Vaga> buscarPorId(long id) {
        return Optional.empty();
    }

    @Override
    public List<Vaga> listarVagas() {
        return List.of();
    }

    @Override
    public void atualizar(Vaga vaga) {

    }
}
