package com.aeso.source.dto.autenticacao;

import java.time.LocalDate;

public record UsuarioCadastrarRequest(String nome, String email, String senha, LocalDate dataNascimento, String cpf) {
}
