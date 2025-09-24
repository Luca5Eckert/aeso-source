package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.repository.curriculo.CurriculoRepository;

import java.util.List;
import java.util.Optional;

public class CurriculoRepositoryAdapter implements CurriculoRepository {
    @Override
    public void adicionar(Curriculo curriculo) {

    }

    @Override
    public Optional<Curriculo> buscarPorId(long id) {
        return Optional.empty();
    }

    @Override
    public List<Curriculo> buscarTodos() {
        return List.of();
    }

    @Override
    public void atualizar(Curriculo curriculo) {

    }

    @Override
    public void deletar(long id) {

    }

    @Override
    public void criar(Curriculo curriculo) {

    }

    @Override
    public Optional<Curriculo> buscarPorEmail(String email) {
        return Optional.empty();
    }

    @Override
    public List<Curriculo> buscarCurriculoIdUsuario(long usuario_id) {
        return List.of();
    }
}
