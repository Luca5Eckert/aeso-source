package com.aeso.source.service.candidatura;

import com.aeso.source.dto.candidatura.CandidaturaAdicionarRequest;
import com.aeso.source.dto.candidatura.CandidaturaAlterarStatusRequest;
import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.exception.ConexaoException;
import com.aeso.source.infrastructure.conexao.Conexao;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.candidatura.exception.CandidaturaException;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.curriculo.exception.CurriculoException;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.model.vaga.exception.VagaException;
import com.aeso.source.repository.EmpresaRepository;
import com.aeso.source.repository.CandidaturaRepository;
import com.aeso.source.repository.CurriculoRepository;
import com.aeso.source.repository.VagaRepository;

import java.sql.SQLException;
import java.util.List;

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
        if (candidaturaAdicionarRequest == null) {
            throw new CandidaturaException("Dados da candidatura não podem ser nulos");
        }

        if (candidaturaRepository.verificarSeUsuarioJaTemCandidaturaComVaga(candidaturaAdicionarRequest.idVaga(), idUsuario)) {
            throw new CandidaturaException("Você já se candidatou para esta vaga.");
        }

        if (!curriculoRepository.curriculoPertenceAoUsuario(candidaturaAdicionarRequest.idCurriculo(), idUsuario)) {
            throw new CurriculoException("Currículo inválido ou não pertence a este usuário. ID: " + candidaturaAdicionarRequest.idCurriculo());
        }

        Vaga vaga = new Vaga(candidaturaAdicionarRequest.idVaga());
        Curriculo curriculo = new Curriculo(candidaturaAdicionarRequest.idCurriculo());
        Candidatura candidatura = new Candidatura(curriculo, vaga, EstadoCandidatura.EM_ENVIO);

        try {
            candidaturaRepository.adicionar(candidatura);
        } catch (ConexaoException conexaoException) {
            throw new VagaException("A vaga selecionada não está mais disponível ou é inválida. ID: " + candidaturaAdicionarRequest.idVaga());
        }
    }
    public List<Candidatura> buscarCandidaturasPorUsuario(long idUsuario) {
        return candidaturaRepository.buscarCandidaturasPorIdUsuario(idUsuario);
    }

    public void remover(long id) {
        candidaturaRepository.buscarPorId(id).orElseThrow( () -> new CandidaturaException("Não encontrado candidatura com id: " + id));

        candidaturaRepository.removerPorId(id);
    }

    public void alterarEstadoCandidatura(CandidaturaAlterarStatusRequest candidaturaAlterarStatusRequest, long idUsuario) {
        if (!empresaRepository.existeUsuarioEmEmpresaCandidatura(idUsuario, candidaturaAlterarStatusRequest.id())) {
            throw new CandidaturaException("Usuário não tem permissão para alterar candidatura");
        }
        candidaturaRepository.alterarEstadoCandidatura(candidaturaAlterarStatusRequest.id(), candidaturaAlterarStatusRequest.estadoCandidatura());
    }

    public List<VisualizarCandidaturasRelacionadasResponse> pegarCandidaturasPorVaga(long idUsuario) { return candidaturaRepository.pegarCandidaturasPorVaga(idUsuario);  }

    public Candidatura buscarCandidaturaPorId(long id) { return candidaturaRepository.buscarPorId(id).orElseThrow( () -> new CandidaturaException(" Candidatura não encontrada: " + id));  }


}
