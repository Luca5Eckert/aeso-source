package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.infrastructure.persistisse.dao.CandidaturaDao;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.repository.CandidaturaRepository;

import java.util.List;
import java.util.Optional;

public class CandidaturaRepositoryAdapter implements CandidaturaRepository {

    private final CandidaturaDao canditaduraDao;

    public CandidaturaRepositoryAdapter(CandidaturaDao canditaduraDao) {
        this.canditaduraDao = canditaduraDao;
    }

    @Override
    public void adicionar(Candidatura candidatura){
        canditaduraDao.adicionar(candidatura);
    }


    @Override
    public List<Candidatura> buscarCandidaturasPorIdUsuario(long idUsuario){
        return canditaduraDao.buscarCandidaturasPorIdUsuario(idUsuario);
    }


    @Override
    public Optional<Candidatura> buscarPorId(long id){
        return canditaduraDao.buscarPorId(id);
    }

    @Override
    public void removerPorId(long id){
        canditaduraDao.removerPorId(id);
    }


    @Override
    public void salvar(Candidatura candidatura){
        canditaduraDao.salvar(candidatura);
    }

    @Override
    public List<VisualizarCandidaturasRelacionadasResponse> pegarCandidaturasPorVaga(long idVaga) { return canditaduraDao.pegarCandidaturasPorVaga(idVaga);}

    @Override
    public void alterarEstadoCandidatura(long id, EstadoCandidatura estadoCandidatura) {
        canditaduraDao.alterarEstadoCandidatura(id, estadoCandidatura);
    }


    @Override
    public boolean verificarSeUsuarioJaTemCandidaturaComVaga(long idVaga, long idUsuario) {
        return canditaduraDao.verificarSeUsuarioJaTemCandidaturaComVaga(idVaga, idUsuario);
    }

}
