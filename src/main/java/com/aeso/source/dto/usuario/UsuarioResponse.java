package com.aeso.source.dto.usuario;

import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.valueobject.Cpf;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.model.usuario.valueobject.Nome;

import java.time.Instant;
import java.time.LocalDate;

public record UsuarioResponse(long id, String nome, String email, String cpf, TipoUsuario tipo, LocalDate dataNascimento, Instant criadoEm, Instant atualizadoEm) {

    @Override
    public String toString() {
        return " " + nome  +  "   " + email;
    }
}
