package com.aeso.source.service.candidatura;

import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.exception.CandidaturaException;
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.repository.UsuarioRepository;
import com.aeso.source.service.candidatura.port.CandidaturaRepository;

public class CandidaturaService {

    private final CandidaturaRepository candidaturaRepository;

    public CandidaturaService(CandidaturaRepository candidaturaRepository) {
        this.candidaturaRepository = candidaturaRepository;
    }

    public void adicionar(Candidatura candidatura) {
        if(candidatura == null) throw new CandidaturaException("Candidatura não pode ser nula");

        candidaturaRepository.adicionar(candidaturaRepository);
    }
}
