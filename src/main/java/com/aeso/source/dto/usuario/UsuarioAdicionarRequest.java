package com.aeso.source.dto.usuario;

import com.aeso.source.model.usuario.enumerator.TipoUsuario;

import java.time.LocalDate;

public record UsuarioAdicionarRequest(String nome, String email, String senha, TipoUsuario tipo, LocalDate dataNascimento, String cpf){
}
