package com.aeso.source.service.usuario.mapper;

import com.aeso.source.dto.usuario.UsuarioAdicionarRequest;
import com.aeso.source.dto.usuario.UsuarioAtualizarRequest;
import com.aeso.source.dto.usuario.UsuarioResponse;
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.valueobject.Cpf;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.model.usuario.valueobject.Nome;

public class UsuarioMapper {

    public Usuario toEntity(UsuarioAdicionarRequest usuarioAdicionarRequest){
        Usuario usuario = new Usuario();

        Nome nome = new Nome(usuarioAdicionarRequest.nome());
        Email email = new Email(usuarioAdicionarRequest.email());
        Cpf cpf = new Cpf(usuarioAdicionarRequest.cpf());

        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(usuarioAdicionarRequest.senha());
        usuario.setTipo(usuarioAdicionarRequest.tipo());
        usuario.setCpf(cpf);
        usuario.setDataNascimento(usuarioAdicionarRequest.dataNascimento());

        return usuario;
    }

    public Usuario toEntity(UsuarioAtualizarRequest usuarioAtualizarRequest){
        Usuario usuario = new Usuario(usuarioAtualizarRequest.id());

        Nome nome = new Nome(usuarioAtualizarRequest.nome());
        Email email = new Email(usuarioAtualizarRequest.email());
        Cpf cpf = new Cpf(usuarioAtualizarRequest.cpf());

        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setTipo(usuarioAtualizarRequest.tipo());
        usuario.setCpf(cpf);
        usuario.setDataNascimento(usuarioAtualizarRequest.dataNascimento());

        return usuario;
    }

    public UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNome().value(), usuario.getEmail().address(), usuario.getCpf().value(), usuario.getTipo(), usuario.getDataNascimento(), usuario.getCriadoEm(), usuario.getAtualizadoEm());
    }
}
