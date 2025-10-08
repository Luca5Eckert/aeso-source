package com.aeso.source.service.autenticacao;

import com.aeso.source.infrastructure.autenticacao.UsuarioDetalhes;
import com.aeso.source.infrastructure.autenticacao.UsuarioDetalhesService;
import com.aeso.source.exception.AutenticacaoCredenciaisException;
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.exception.EmailException;
import com.aeso.source.model.usuario.exception.UsuarioException;
import com.aeso.source.repository.UsuarioRepository;
import com.aeso.source.service.autenticacao.validador.PasswordValidator;
import com.aeso.source.service.usuario.port.PasswordEncoder;

public class AutenticacaoService {

    private final UsuarioDetalhesService usuarioDetalhesService;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;

    public AutenticacaoService(
            UsuarioDetalhesService usuarioDetalhesService,
            PasswordEncoder passwordEncoder,
            UsuarioRepository usuarioRepository) {
        this.usuarioDetalhesService = usuarioDetalhesService;
        this.passwordEncoder = passwordEncoder;
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioDetalhes login(String email, String senha) {
        UsuarioDetalhes usuarioDetalhes = usuarioDetalhesService.carregarUsuarioDetalhes(email);

        if (!passwordEncoder.comparar(senha, usuarioDetalhes.senha())) {
            throw new AutenticacaoCredenciaisException("Credenciais inválidas");
        }

        return usuarioDetalhes;
    }

    public void cadastrar(Usuario usuario) {
        if (usuario == null) {
            throw new UsuarioException("Usuário não pode ser nulo");
        }

        if (usuarioRepository.buscarPorEmail(usuario.getEmail().address()).isPresent()) throw new EmailException("Email já em uso");
        if (usuarioRepository.buscarPorCpf(usuario.getCpf().value()).isPresent()) throw new UsuarioException("Cpf já em uso");


        PasswordValidator.validar(usuario.getSenha());

        String senhaCriptografada = passwordEncoder.criptografar(usuario.getSenha());
        usuario.setSenha(senhaCriptografada);

        usuarioRepository.adicionar(usuario);
    }
}
