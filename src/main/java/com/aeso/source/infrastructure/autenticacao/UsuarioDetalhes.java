package com.aeso.source.infrastructure.autenticacao;

import com.aeso.source.model.usuario.enumerator.TipoUsuario;

public record UsuarioDetalhes(long idUsuario, String senha, TipoUsuario tipo) {


}
