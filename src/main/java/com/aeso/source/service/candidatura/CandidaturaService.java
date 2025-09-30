package com.aeso.source.service.candidatura;

import com.aeso.source.dto.candidatura.CandidaturaAdicionarRequest;
import com.aeso.source.dto.candidatura.CandidaturaAlterarStatusRequest;
import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.candidatura.exception.CandidaturaException;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.curriculo.exception.CurriculoException;
import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.model.vaga.exception.VagaException;
import com.aeso.source.repository.EmpresaRepository;
import com.aeso.source.repository.CandidaturaRepository;
import com.aeso.source.repository.CurriculoRepository;
import com.aeso.source.repository.VagaRepository;

import java.util.List;
import java.util.Optional;

public class CandidaturaService {

    private final CandidaturaRepository candidaturaRepository;

    private final VagaRepository vagaRepository;
    private final CurriculoRepository curriculoRepository;
    private final EmpresaRepository empresaRepository;

    public CandidaturaService(CandidaturaRepository candidaturaRepository, VagaRepository vagaRepository, CurriculoRepository curriculoRepository, EmpresaRepository empresaRepository) {
        this.candidaturaRepository = candidaturaRepository;
        this.vagaRepository = vagaRepository;
        this.curriculoRepository = curriculoRepository;
        this.empresaRepository = empresaRepository;
    }

    public void adicionar(CandidaturaAdicionarRequest candidaturaAdicionarRequest, long idUsuario) {
        if(candidaturaAdicionarRequest == null) throw new CandidaturaException("Candidatura não pode ser nula");

        if(candidaturaRepository.verificarSeUsuarioJaTemCandidaturaComVaga(candidaturaAdicionarRequest.idVaga(), idUsuario)) throw new CandidaturaException("Usuário só pode ter um candidatura por vaga");

        if(!curriculoRepository.existeComId(candidaturaAdicionarRequest.idCurriculo())) throw new CurriculoException("Curriculo não encontrado com o id: " + candidaturaAdicionarRequest.idCurriculo());
        if(!vagaRepository.existeComId(candidaturaAdicionarRequest.idVaga())) throw new VagaException("Vaga não encontrada com o id: " + candidaturaAdicionarRequest.idVaga());

        Vaga vaga = new Vaga(candidaturaAdicionarRequest.idVaga());
        Curriculo curriculo = new Curriculo(candidaturaAdicionarRequest.idCurriculo());

        Candidatura candidatura = new Candidatura(curriculo, vaga, EstadoCandidatura.EM_ENVIO);

        candidaturaRepository.adicionar(candidatura);
    }

    public List<Candidatura> buscarCandidaturasPorUsuario(long idUsuario) {
        return candidaturaRepository.buscarCandidaturasPorIdUsuario(idUsuario);
    }

    public void remover(long id) {
        candidaturaRepository.buscarPorId(id).orElseThrow( () -> new CandidaturaException("Não encontrado candidatura com id: " + id));

        candidaturaRepository.removerPorId(id);
    }

    public void alterarEstadoCandidatura(CandidaturaAlterarStatusRequest candidaturaAlterarStatusRequest, long idUsuario) {
        var candidatura = candidaturaRepository.buscarPorId(candidaturaAlterarStatusRequest.id()).orElseThrow( () -> new CandidaturaException("Candidatura não encontrada com o id: " + candidaturaAlterarStatusRequest.id()));

        Empresa empresa = candidatura.getVaga().getEmpresa();

        if (!empresaRepository.existeUsuarioEmEmpresa(idUsuario, empresa.getId())) {
            throw new CandidaturaException("Usuário não tem permissão para alterar candidatura");
        }

        candidatura.setEstadoCandidatura(candidaturaAlterarStatusRequest.estadoCandidatura());
        candidaturaRepository.salvar(candidatura);
    }

    public List<VisualizarCandidaturasRelacionadasResponse> pegarCandidaturasPorVaga(long idUsuario) { return candidaturaRepository.pegarCandidaturasPorVaga(idUsuario);  }

    public Candidatura buscarCandidaturaPorId(long id) { return candidaturaRepository.buscarPorId(id).orElseThrow( () -> new CandidaturaException(" Candidatura não encontrada: " + id));  }

    public List<Candidatura> pegarCandidaturasPorVaga(long idUsuario) { return candidaturaRepository.pegarCandidaturasPorVaga(idUsuario);  }

}
