package com.aeso.source.infrastructure.persistisse.repository;

import com.aeso.source.infrastructure.persistisse.dao.EmpresaDao;
import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.repository.EmpresaRepository;

import java.util.List;
import java.util.Optional;

public class EmpresaRepositoryAdapter implements EmpresaRepository {

    private final EmpresaDao empresaDao;

    public EmpresaRepositoryAdapter(EmpresaDao empresaDao) { this.empresaDao = empresaDao; }

    @Override
    public void adicionar(Empresa empresa) {
        empresaDao.adicionar(empresa);
    }

    @Override
    public Optional<Empresa> buscarPorNome(String nome) {
        return empresaDao.buscarPorNome(nome);
    }

    @Override
    public Optional<Empresa> buscarPorid(Long id) {
        return empresaDao.buscarPorId(id);
    }

    @Override
    public void deletarPorId(long id) {
        empresaDao.deletarPorId(id);
    }

    @Override
    public void deletarPorNome(String nome) {
        empresaDao.deletarPorNome(nome);
    }

    @Override
    public void atualizarEmpresa(Empresa empresa) {
        empresaDao.atualizar(empresa);
    }

    @Override
    public List<Empresa> buscarEmpresas() {
        return empresaDao.buscarEmpresas();
    }

    @Override
    public List<Empresa> buscarEmpresasIdUsuario(long id) { return empresaDao.pegarEmpresaIdUsuario(id); }


    @Override
    public boolean existeUsuarioEmEmpresaCandidatura(long idUsuario, long id){
        return empresaDao.existeUsuarioEmEmpresaCandidatura(idUsuario, id);
    }

    @Override
    public List<Empresa> pegarEmpresasNaoAssociadas(long idUsuario) {
        return empresaDao.pegarEmpresasNaoAssociadas(idUsuario);
    }

}
