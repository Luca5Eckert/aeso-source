package com.aeso.source.repository;

import com.aeso.source.model.empresa.Empresa;

import java.util.List;
import java.util.Optional;

public interface EmpresaRepository {

    void adicionar(Empresa empresa);

    Optional<Empresa> buscarPorNome(String nome);

    Optional<Empresa> buscarPorid(Long id);

    void deletarPorId(long id);

    void deletarPorNome(String nome);

    void atualizarEmpresa(Empresa empresa);

    List<Empresa> buscarEmpresas();

    List<Empresa> buscarEmpresas(int limit, int offset);

    List<Empresa> buscarEmpresasIdUsuario(long id);

    public boolean existeUsuarioEmEmpresa(long idUsuario, long id);

}