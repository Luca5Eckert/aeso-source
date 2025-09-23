package com.aeso.source.service.autenticacao.mapper;

import com.aeso.source.dto.autenticacao.UsuarioRegistrarRequest;
import com.aeso.source.dto.usuario.UsuarioAdicionarRequest;
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.valueobject.Cpf;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.model.usuario.valueobject.Nome;

public class AutenticacaoMapper {
    public Usuario toEntity(UsuarioRegistrarRequest usuarioRegistrarRequest){
        Usuario usuario = new Usuario();

        Nome nome = new Nome(usuarioRegistrarRequest.nome());
        Email email = new Email(usuarioRegistrarRequest.email());
        Cpf cpf = new Cpf(usuarioRegistrarRequest.cpf());

        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(usuarioRegistrarRequest.senha());
        usuario.setCpf(cpf);
        usuario.setTipo(TipoUsuario.CANDIDATO);
        usuario.setDataNascimento(usuarioRegistrarRequest.dataNascimento());

        return usuario;
    }

}
