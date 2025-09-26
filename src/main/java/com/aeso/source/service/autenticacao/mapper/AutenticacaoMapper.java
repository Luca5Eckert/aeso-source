package com.aeso.source.service.autenticacao.mapper;

import com.aeso.source.dto.autenticacao.UsuarioCadastrarRequest;
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.valueobject.Cpf;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.model.usuario.valueobject.Nome;

public class AutenticacaoMapper {
    public Usuario toEntity(UsuarioCadastrarRequest usuarioCadastrarRequest){
        Usuario usuario = new Usuario();

        Nome nome = new Nome(usuarioCadastrarRequest.nome());
        Email email = new Email(usuarioCadastrarRequest.email());
        Cpf cpf = new Cpf(usuarioCadastrarRequest.cpf());

        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(usuarioCadastrarRequest.senha());
        usuario.setCpf(cpf);
        usuario.setTipo(TipoUsuario.CANDIDATO);
        usuario.setDataNascimento(usuarioCadastrarRequest.dataNascimento());

        return usuario;
    }

}
