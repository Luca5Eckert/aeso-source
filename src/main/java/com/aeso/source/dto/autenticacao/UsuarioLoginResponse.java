package com.aeso.source.dto.autenticacao;

import com.aeso.source.model.usuario.enumerator.TipoUsuario;

public record UsuarioLoginResponse(long usuarioId, TipoUsuario tipoUsuario) {
}
