package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.dto.curriculo.VisualizarCurriculoResponse;
import com.aeso.source.infrastructure.persistisse.dao.CurriculoDao;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.repository.CurriculoRepository;

import java.util.List;
import java.util.Optional;

public class CurriculoRepositoryAdapter implements CurriculoRepository {

    private final CurriculoDao curriculoDao;

    public CurriculoRepositoryAdapter(CurriculoDao curriculoDao) {
        this.curriculoDao = curriculoDao;
    }

    @Override
    public void adicionar(Curriculo curriculo) {
        curriculoDao.adicionar(curriculo);
    }

    @Override
    public Optional<Curriculo> buscarPorId(long id) {
        return curriculoDao.buscarPorId(id);
    }

    @Override
    public List<Curriculo> buscarTodos() {
        return curriculoDao.buscarTodos();
    }

    @Override
    public void atualizar(Curriculo curriculo) {
        curriculoDao.atualizar(curriculo);
    }

    @Override
    public void deletar(long id) {
        curriculoDao.deletar(id);
    }

    @Override
    public List<Curriculo> buscarPorEmail(String email) {
        return curriculoDao.buscarPorEmail(email);
    }

    @Override
    public List<Curriculo> buscarCurriculoIdUsuario(long usuarioId) {
        return curriculoDao.buscarCurriculoIdUsuario(usuarioId);
    }

    @Override
    public boolean curriculoPertenceAoUsuario(long curriculoId, long usuarioId) {
        return curriculoDao.curriculoPertenceAoUsuario(curriculoId, usuarioId);
    }

    @Override
    public Optional<VisualizarCurriculoResponse> pegarCurriculoPorCandidatura(long idCurriculo) {return curriculoDao.pegarCurriculo(idCurriculo);}

}
