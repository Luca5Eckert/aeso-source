package com.aeso.source.dto;

import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.valueobject.Cpf;

import java.time.LocalDate;

public record UsuarioAdicionarRequest(String nome, String email, String senha, TipoUsuario tipo, LocalDate dataNascimento, String cpf){
}
