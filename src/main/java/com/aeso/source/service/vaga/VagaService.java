package com.aeso.source.service.vaga;

import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.repository.EmpresaRepository;
import com.aeso.source.repository.VagaRepository;

import java.util.List;

public class VagaService {

    private  final VagaRepository vagaRepository;
    private final EmpresaRepository empresaRepository;

    public VagaService(VagaRepository vagaRepository, EmpresaRepository empresaRepository) {
        this.vagaRepository = vagaRepository;
        this.empresaRepository = empresaRepository;
    }

    public void adicionarVaga(Vaga vaga, long empresaId) throws Exception {
        Empresa empresa = empresaRepository.buscarPorId(empresaId);
        vaga.setEmpresa(empresa);

        vagaRepository.adicionar(vaga);
    }

    public Vaga buscarVagaPorId(long id) throws Exception {
        return vagaRepository.buscarPorId(id).orElseThrow( () -> new Exception("Vaga não encontrada"));
    }

    public void deletarPorId(long id) throws Exception {
        if(vagaRepository.buscarPorId(id).isEmpty()) throw new Exception("Vaga inexistente");

        vagaRepository.deletar(id);
    }

    public void atualizarVaga(Vaga vaga) throws Exception {
        if (vaga == null) throw new Exception("Vaga não pode ser nula");

        vagaRepository.atualizar(vaga);
    }

    public List<Vaga> listarVaga(){
        return vagaRepository.listarVagas();
    }
}
