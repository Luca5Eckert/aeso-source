package com.aeso.source.model.vaga;

import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.tag.Tag;
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public class Vaga {

    private long id;
    private String titulo;
    private String descricao;
    private LocalDateTime dataPublicacao;
    private Date abertaAte;
    private Empresa empresa;
    private ModeloDeTrabalho modeloDeTrabalho;
    private TipoVaga tipoVaga;
    private List<Tag> requisitos;
    private long adicionadoPor;
    private LocalDateTime atualizadoEm;

    public Vaga() {
        this.adicionadoPor = -1;
        this.dataPublicacao = LocalDateTime.now();
        this.atualizadoEm = LocalDateTime.now();
    }

    public Vaga(long id) {
        this.id = id;
        this.adicionadoPor = -1;
        this.dataPublicacao = LocalDateTime.now();
        this.atualizadoEm = LocalDateTime.now();
    }

    public Vaga(long id, String descricao, String titulo, Date abertaAte, Empresa empresa, ModeloDeTrabalho modeloDeTrabalho, TipoVaga tipoVaga, List requisitos, long adicionadoPor) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.abertaAte = abertaAte;
        this.empresa = empresa;
        this.modeloDeTrabalho = modeloDeTrabalho;
        this.tipoVaga = tipoVaga;
        this.requisitos = requisitos;
        this.adicionadoPor = adicionadoPor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(LocalDateTime dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public Date getAbertaAte() {
        return abertaAte;
    }

    public void setAbertaAte(Date abertaAte) {
        this.abertaAte = abertaAte;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public ModeloDeTrabalho getModeloDeTrabalho() {
        return modeloDeTrabalho;
    }

    public void setModeloDeTrabalho(ModeloDeTrabalho modeloDeTrabalho) {
        this.modeloDeTrabalho = modeloDeTrabalho;
    }

    public TipoVaga getTipoVaga() {
        return tipoVaga;
    }

    public void setTipoVaga(TipoVaga tipoVaga) {
        this.tipoVaga = tipoVaga;
    }

    public List<Tag> getRequisitos() {
        return requisitos;
    }

    public void setRequisitos(List<Tag> requisitos) {
        this.requisitos = requisitos;
    }

    public long getAdicionadoPor() {
        return adicionadoPor;
    }

    public void setAdicionadoPor(long adicionadoPor) {
        this.adicionadoPor = adicionadoPor;
    }

    public LocalDateTime getAtualizadoEm() {
        return atualizadoEm;
    }

    public void setAtualizadoEm(LocalDateTime atualizadoEm) {
        this.atualizadoEm = atualizadoEm;
    }
}
