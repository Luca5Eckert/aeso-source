package com.aeso.source.infrastructure.persistisse.dao;

import com.aeso.source.exception.ConexaoException;
import com.aeso.source.infrastructure.conexao.Conexao;
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.valueobject.Cpf;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.model.usuario.valueobject.Nome;

import java.sql.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioDao {


    public void adicionar(Usuario usuario) {
        String sql = "INSERT INTO usuario (nome, email, senha, tipo, data_nascimento, cpf) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNome().value());
            ps.setString(2, usuario.getEmail().address());
            ps.setString(3, usuario.getSenha()); // Assumindo que a senha já está hasheada
            ps.setString(4, usuario.getTipo().name());
            ps.setDate(5, Date.valueOf(usuario.getDataNascimento()));
            ps.setString(6, usuario.getCpf().value()); // Salva o CPF com formatação

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao conectar o banco de dados");
        }
    }


    public Optional<Usuario> buscarPorEmail(String email) {
        String sql = """
                SELECT id
                , senha
                , tipo
                FROM usuario
                WHERE email = ?
                """;
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    long id = rs.getLong("id");
                    String senha = rs.getString("senha");
                    String tipoUsuario = rs.getString("tipo");

                    Usuario usuario = new Usuario(id);
                    usuario.setEmail(new Email(email));
                    usuario.setSenha(senha);
                    usuario.setTipo(TipoUsuario.valueOf(tipoUsuario));

                    return Optional.of(usuario);
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao conectar o banco de dados: " + e.getMessage());
        }
        return Optional.empty();
    }


    public Optional<Usuario> buscarPorId(long id) {
        String sql = "SELECT * FROM usuario WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearUsuario(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao conectar o banco de dados");
        }
        return Optional.empty();
    }


    public void deletarPorEmail(String email) {
        String sql = "DELETE FROM usuario WHERE email = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao conectar o banco de dados");
        }
    }


    public void deletarPorId(long id) {
        String sql = "DELETE FROM usuario WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao conectar o banco de dados: " + e.getMessage());
        }
    }


    public void atualizar(Usuario usuario) {
        String sql = "UPDATE usuario SET nome = ?, email = ?, tipo = ?, data_nascimento = ?, cpf = ?, atualizado_em = CURRENT_TIMESTAMP WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNome().value());
            ps.setString(2, usuario.getEmail().address());
            ps.setString(3, usuario.getTipo().name());
            ps.setDate(4, Date.valueOf(usuario.getDataNascimento()));
            ps.setString(5, usuario.getCpf().value());
            ps.setLong(6, usuario.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao conectar o banco de dados: " + e.getMessage());
        }
    }


    public List<Usuario> buscarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                usuarios.add(mapearUsuario(rs));
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao conectar o banco de dados");
        }
        return usuarios;
    }

    /**
     * Método auxiliar para mapear uma linha do ResultSet para um objeto Usuario.
     * Evita repetição de código nos métodos de busca.
     */
    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        long id = rs.getLong("id");
        Nome nome = new Nome(rs.getString("nome"));
        Email email = new Email(rs.getString("email"));
        String senha = rs.getString("senha");
        TipoUsuario tipo = TipoUsuario.valueOf(rs.getString("tipo"));
        LocalDate dataNascimento = rs.getDate("data_nascimento").toLocalDate();
        Cpf cpf = new Cpf(rs.getString("cpf"));
        Instant criadoEm = rs.getTimestamp("criado_em").toInstant();
        Instant atualizadoEm = rs.getTimestamp("atualizado_em").toInstant();

        return new Usuario(id, nome, email, cpf, senha, tipo, dataNascimento, criadoEm, atualizadoEm);
    }

    /**
     * Insere um registro na tabela de associação 'usuario_empresa' para vincular
     * um usuário (recrutador) a uma empresa.
     *
     * @param usuarioId O ID do usuário a ser associado.
     * @param empresaId O ID da empresa a ser associada.
     */
    public void associarEmpresa(long usuarioId, long empresaId) {
        // Query SQL para inserir na tabela de junção
        String sql = "INSERT INTO usuario_empresa (usuario_id, empresa_id) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, usuarioId);
            ps.setLong(2, empresaId);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new ConexaoException("Erro ao associar usuário à empresa: " + e.getMessage());
        }
    }

    public Optional<Usuario> buscarPorCpf(String cpf) {
        String sql = """
                SELECT id
                , email
                , senha
                , tipo
                FROM usuario
                WHERE cpf = ?
                """;
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cpf);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    long id = rs.getLong("id");
                    String senha = rs.getString("senha");
                    String tipoUsuario = rs.getString("tipo");

                    Usuario usuario = new Usuario(id);
                    usuario.setEmail(new Email(rs.getString("email")));
                    usuario.setSenha(senha);
                    usuario.setTipo(TipoUsuario.valueOf(tipoUsuario));

                    return Optional.of(usuario);
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao conectar o banco de dados: " + e.getMessage());
        }
        return Optional.empty();
    }
}