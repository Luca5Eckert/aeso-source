package com.aeso.source.service.empresa;

import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.empresa.exception.EmpresaException;
import com.aeso.source.model.empresa.exception.NomeException;
import com.aeso.source.model.empresa.valueobject.Nome;
import com.aeso.source.repository.EmpresaRepository;
import com.aeso.source.service.empresa.mapper.EmpresaMapper;

import java.util.List;

public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public void adicionarEmpresa(Empresa empresa){

        if (empresa == null) throw new EmpresaException("Empresa não pode ser Nula");

        if (empresaRepository.buscarPorNome(empresa.getNome().value()).isPresent()){
            throw new NomeException("Já existe uma empresa com este nome");
        }
        empresaRepository.adicionar(empresa);
    }

    public Empresa buscarEmpresaPorNome (String nome){
        return empresaRepository.buscarPorNome(nome).orElseThrow( () -> new EmpresaException("Empresa não encontrada com nome: " + nome));
    }

    public Empresa buscarEmpresaPorId(long id) {
        return empresaRepository.buscarPorid(id).orElseThrow( () -> new EmpresaException("Empresa não encontrada com id: " + id));
    }

    public void deletarPorId(long id) {
        if(empresaRepository.buscarPorid(id).isEmpty()) throw new EmpresaException("Empresa não existe com o id: " + id);

        empresaRepository.deletarPorId(id);

    }

    public void atualizarEmpresa (Empresa empresa){
        if(empresa == null) throw new EmpresaException("Empresa não pode ser nula");

        empresaRepository.atualizarEmpresa(empresa);
    }

    public void deletarEmpresaPorNome(String nome) {
        if(empresaRepository.buscarPorNome(nome).isEmpty()) throw  new EmpresaException("Empresa não existe com o nome: " + nome);

        empresaRepository.deletarPorNome(nome);
    }

    public List<Empresa> buscarEmpresas() {
        return empresaRepository.buscarEmpresas();
    }

    public List<Empresa> buscarEmpresaIdUsuario(long id){
        return empresaRepository.buscarEmpresasIdUsuario(id);
    }

    public List<Empresa> pegarEmpresasNaoAssociadas(long idUsuario) {
        return empresaRepository.pegarEmpresasNaoAssociadas(idUsuario);
    }
}
