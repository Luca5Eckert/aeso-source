package com.aeso.source.model.usuario;

import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.valueobject.Cpf;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.model.usuario.valueobject.Nome;

import java.time.Instant;
import java.time.LocalDate;

public class Usuario {

    private final long id;

    private Nome nome;

    private Email email;

    private Cpf cpf;

    private String senha;

    private TipoUsuario tipo;

    private LocalDate dataNascimento;

    private final Instant criadoEm;

    private Instant atualizadoEm;

    public Usuario(Nome nome, Email email, Cpf cpf, String senha, TipoUsuario tipo, LocalDate dataNascimento) {
        this.id = -1;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.tipo = tipo;
        this.dataNascimento = dataNascimento;
        this.criadoEm = null;
    }

    public Usuario(long id, Nome nome, Email email,  Cpf cpf, String senha, TipoUsuario tipo, LocalDate dataNascimento, Instant criadoEm, Instant atualizadoEm) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.tipo = tipo;
        this.dataNascimento = dataNascimento;
        this.criadoEm = criadoEm;
        this.atualizadoEm = atualizadoEm;
    }

    public Usuario() {
        this.id = -1;
        this.criadoEm = null;
    }

    public Usuario(long id) {
        this.id = id;
        this.criadoEm = null;
    }

    public long getId() {
        return id;
    }

    public Nome getNome() {
        return nome;
    }

    public void setNome(Nome nome) {
        this.nome = nome;
    }

    public Email getEmail() {
        return email;
    }

    public void setEmail(Email email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }

    public void setTipo(TipoUsuario tipo) {
        this.tipo = tipo;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Cpf getCpf() {
        return cpf;
    }

    public void setCpf(Cpf cpf) {
        this.cpf = cpf;
    }

    public Instant getCriadoEm() {
        return criadoEm;
    }

    public Instant getAtualizadoEm() {
        return atualizadoEm;
    }

    public void setAtualizadoEm(Instant atualizadoEm) {
        this.atualizadoEm = atualizadoEm;
    }

}
