package com.aeso.source.service.vaga;

import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.dto.filtro.Filtro;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.empresa.exception.EmpresaException;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.model.vaga.exception.VagaException;
import com.aeso.source.repository.EmpresaRepository;
import com.aeso.source.repository.VagaRepository;
import com.aeso.source.service.filtro.ConsultaProvider;
import com.aeso.source.service.filtro.ConsultaSpecification;

import java.util.List;

public class VagaService {

    private  final VagaRepository vagaRepository;
    private final EmpresaRepository empresaRepository;

    public VagaService(VagaRepository vagaRepository, EmpresaRepository empresaRepository) {
        this.vagaRepository = vagaRepository;
        this.empresaRepository = empresaRepository;
    }

    public void adicionarVaga(Vaga vaga, long empresaId) {
        Empresa empresa = empresaRepository.buscarPorid(empresaId).orElseThrow(() -> new EmpresaException("Empresa não encontrado com o id: " + empresaId));
        vaga.setEmpresa(empresa);

        vagaRepository.adicionar(vaga);
    }

    public Vaga buscarVagaPorId(long id){
        return vagaRepository.buscarPorId(id).orElseThrow( () -> new VagaException("Vaga não encontrada"));
    }

    public void deletarPorId(long id){
        if(vagaRepository.buscarPorId(id).isEmpty()) throw new VagaException("Vaga inexistente");

        vagaRepository.deletar(id);
    }

    public void atualizarVaga(Vaga vaga) {
        if (vaga == null) throw new VagaException("Vaga não pode ser nula");

        vagaRepository.atualizar(vaga);
    }

    public List<Vaga> listarVaga(){
        return vagaRepository.listarVagas();
    }

    public List<Vaga> listaVagaPorEmpresa() {
        return vagaRepository.listarVagaPorEmpresa();
    }

    public List<Vaga> pegarVagasPorRecrutador(long idSessao) { return vagaRepository.pegarVagasPorRecrutador(idSessao);    }

    public List<Vaga> pegarVagasComFiltro(Filtro filtro, long idUsuario) {
        ConsultaProvider consultaProvider = new ConsultaProvider();
        ConsultaSpecification consultaSpecification = consultaProvider.criarConsulta(filtro);

        return vagaRepository.pegarVagasComFiltro(consultaSpecification, idUsuario);
    }

    public List<Vaga> pegarVagasPorRecrutador(long idSessao) { return vagaRepository.pegarVagasPorRecrutador(idSessao);    }
}
