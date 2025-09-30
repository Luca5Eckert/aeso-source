package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.infrastructure.persistisse.dao.VagaDao;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.repository.VagaRepository;
import com.aeso.source.service.filtro.ConsultaSpecification;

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
        vagaDao.deletar(id);
    }

    @Override
    public Optional<Vaga> buscarPorId(long id) {
        return vagaDao.buscarPorId(id);
    }

    @Override
    public List<Vaga> listarVagas() {
        return vagaDao.listarTodas();
    }

    @Override
<<<<<<< HEAD
    public List<Vaga> listarVagaPorEmpresa() {return vagaDao.listarVagaPorEmpresa();}
=======
    public List<Vaga> listarVagaPorEmpresa() {
        return List.of();
    }
>>>>>>> 261607adb56b4ae1eb3443d085bdc03fbc0a6a16

    @Override
    public void atualizar(Vaga vaga) {
        vagaDao.atualizar(vaga);
    }

    @Override
    public List<Vaga> pegarVagasComFiltro(ConsultaSpecification consultaSpecification, long idUsuario) {
        return vagaDao.pegarVagasComFiltro(consultaSpecification, idUsuario);
    }

    @Override
    public List<Vaga> pegarVagasPorRecrutador(long idSessao) {
        return vagaDao.pegarVagasPorRecrutador(idSessao);
    }

    @Override
    public boolean existeComId(long id) {
        return vagaDao.existeComId(id);
    }


}
