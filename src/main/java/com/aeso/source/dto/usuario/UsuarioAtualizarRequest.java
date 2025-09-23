package com.aeso.source.dto.usuario;

import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import java.time.LocalDate;

public record UsuarioAtualizarRequest(long id, String nome, String email, String cpf, TipoUsuario tipo, LocalDate dataNascimento) {
}
