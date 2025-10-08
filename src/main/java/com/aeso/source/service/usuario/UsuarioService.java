package com.aeso.source.service.usuario;

import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.exception.EmailException;
import com.aeso.source.model.usuario.exception.UsuarioException;
import com.aeso.source.repository.UsuarioRepository;
import com.aeso.source.service.usuario.port.PasswordEncoder;

import java.util.List;

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEnconder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEnconder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEnconder = passwordEnconder;
    }

    public void adicionarUsuario(Usuario usuario) {
        if(usuario == null) throw new UsuarioException("Usuário não pode ser nulo");

        String senhaCriptografada = passwordEnconder.criptografar(usuario.getSenha());

        usuario.setSenha(senhaCriptografada);

        if(usuarioRepository.buscarPorEmail(usuario.getEmail().address()).isPresent()) throw new EmailException("Email já em uso");
        if(usuarioRepository.buscarPorCpf(usuario.getCpf().value()).isPresent()) throw new UsuarioException("Cpf já em uso");

        usuarioRepository.adicionar(usuario);
    }

    public Usuario buscarUsuarioPorId(long id) {
        return usuarioRepository.buscarPorId(id).orElseThrow( () -> new UsuarioException("Usuário não encontrado com o id: " + id));
    }


    public Usuario buscarUsuarioPorEmail(String email) {
        return usuarioRepository.buscarPorEmail(email).orElseThrow( () -> new UsuarioException("Usuário não encontrado com o email: " + email));
    }

    public void deletarPorId(long id) {
        usuarioRepository.buscarPorId(id).orElseThrow(() -> new UsuarioException("Usuário não existe com o id: " + id));

        usuarioRepository.deletarPorId(id);
    }

    public void deletarPorEmail(String email) {
        if(usuarioRepository.buscarPorEmail(email).isEmpty()) throw new UsuarioException("Usuário não existe com o email: " + email);

        usuarioRepository.deletarPorEmail(email);

    }

    public void atualizarUsuario(Usuario usuario) {
        if(usuario == null) throw new UsuarioException("Usuário não pode ser nulo");

        usuarioRepository.atualizar(usuario);
    }


    public List<Usuario> buscarUsuarios() {
        return usuarioRepository.buscarUsuarios();
    }

    public void associarEmpresa(long usuarioId, long empresaId) {
        usuarioRepository.associarEmpresa(usuarioId, empresaId);
    }
}
