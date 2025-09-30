package com.aeso.source.model.candidatura;

import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.candidatura.exception.CandidaturaEstadoException;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.vaga.Vaga;

public class Candidatura {

    private final long id;

    private final Curriculo curriculo;

    private final Vaga vaga;

    private EstadoCandidatura estadoCandidatura;

    public Candidatura(Curriculo curriculo, Vaga vaga, EstadoCandidatura estadoCandidatura) {
        this.id = -1;
        this.curriculo = curriculo;
        this.vaga = vaga;
        this.estadoCandidatura = estadoCandidatura;
    }

    public Candidatura(long id, Curriculo curriculo, Vaga vaga, EstadoCandidatura estadoCandidatura) {
        this.id = id;
        this.curriculo = curriculo;
        this.vaga = vaga;
        this.estadoCandidatura = estadoCandidatura;
    }

    public Candidatura(long id) {
        this.id = id;
        this.curriculo = null;
        this.vaga = null;
        this.estadoCandidatura = null;
    }

    public Candidatura() {
        this.id = 0;
        this.curriculo = null;
        this.vaga = null;
        this.estadoCandidatura = null;
    }

    public Candidatura() {
        this.id = 0;
        this.curriculo = null;
        this.vaga = null;
        this.estadoCandidatura = null;
    }

    public long getId() {
        return id;
    }

    public Curriculo getCurriculo() {
        return curriculo;
    }

    public Vaga getVaga() {
        return vaga;
    }

    public EstadoCandidatura getEstadoCandidatura() {
        return estadoCandidatura;
    }

    public void setEstadoCandidatura(EstadoCandidatura estadoCandidatura) {
        if(estadoCandidatura == EstadoCandidatura.ACEITA) {
            throw new CandidaturaEstadoException("Não é possível alterar o estado da candidatura após ser aceita");
        }
        this.estadoCandidatura = estadoCandidatura;
    }

}
