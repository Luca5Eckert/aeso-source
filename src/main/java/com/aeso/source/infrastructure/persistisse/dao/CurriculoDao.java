package com.aeso.source.infrastructure.persistisse.dao;

import com.aeso.source.dto.curriculo.VisualizarCurriculoResponse;
import com.aeso.source.exception.ConexaoException;
import com.aeso.source.infrastructure.conexao.Conexao;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.curriculo.enumerator.Escolaridade;
import com.aeso.source.model.usuario.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CurriculoDao {

    public Curriculo adicionar(Curriculo curriculo) {
        String sql = "INSERT INTO curriculo (formacao, escolaridade, descricao, usuario_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, curriculo.getFormacao());
            ps.setString(2, curriculo.getEscolaridade().name());
            ps.setString(3, curriculo.getDescricao());
            ps.setLong(4, curriculo.getUsuario().getId());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return new Curriculo(
                                                rs.getLong(1),
                            curriculo.getUsuario(),
                            curriculo.getFormacao(),
                            curriculo.getEscolaridade(),
                            curriculo.getDescricao()
                                        );
                }
            }
            throw new ConexaoException("Falha ao recuperar o ID do currículo inserido.");
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao adicionar currículo: " + e.getMessage());
        }
    }

    public Optional<Curriculo> buscarPorId(long id) {
        String sql = """
                SELECT c.id AS curriculo_id, c.formacao, c.escolaridade, c.descricao,
                       u.id AS usuario_id, u.nome, u.email, u.cpf, u.senha, u.tipo, u.data_nascimento,
                       u.criado_em, u.atualizado_em
                FROM curriculo c
                INNER JOIN usuario u ON c.usuario_id = u.id
                WHERE c.id = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearCurriculo(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar currículo por ID: " + id);
        }
        return Optional.empty();
    }

    public List<Curriculo> buscarTodos() {
        List<Curriculo> curriculos = new ArrayList<>();
        String sql = """
                SELECT c.id AS curriculo_id, c.formacao, c.escolaridade, c.descricao,
                       u.id AS usuario_id, u.nome, u.email, u.cpf, u.senha, u.tipo, u.data_nascimento,
                       u.criado_em, u.atualizado_em
                FROM curriculo c
                INNER JOIN usuario u ON c.usuario_id = u.id
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                curriculos.add(mapearCurriculo(rs));
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar todos os currículos");
        }
        return curriculos;
    }

    public void atualizar(Curriculo curriculo) {
        String sql = "UPDATE curriculo SET formacao = ?, escolaridade = ?, descricao = ?, usuario_id = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, curriculo.getFormacao());
            ps.setString(2, curriculo.getEscolaridade().name());
            ps.setString(3, curriculo.getDescricao());
            ps.setLong(4, curriculo.getUsuario().getId());
            ps.setLong(5, curriculo.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao atualizar currículo");
        }
    }

    public void deletar(long id) {
        String sql = "DELETE FROM curriculo WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao deletar currículo por ID: " + id);
        }
    }

    public List<Curriculo> buscarPorEmail(String email) {
        List<Curriculo> curriculos = new ArrayList<>();
        String sql = """
                SELECT c.id AS curriculo_id, c.formacao, c.escolaridade, c.descricao,
                       u.id AS usuario_id, u.nome, u.email, u.cpf, u.senha, u.tipo, u.data_nascimento,
                       u.criado_em, u.atualizado_em
                FROM curriculo c
                INNER JOIN usuario u ON c.usuario_id = u.id
                WHERE u.email = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    curriculos.add(mapearCurriculo(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar currículo por email: " + email);
        }
        return curriculos;
    }

    public List<Curriculo> buscarCurriculoIdUsuario(long usuarioId) {
        List<Curriculo> curriculos = new ArrayList<>();
        String sql = """
                SELECT c.id AS curriculo_id, c.formacao, c.escolaridade, c.descricao,
                       u.id AS usuario_id, u.nome, u.email, u.cpf, u.senha, u.tipo, u.data_nascimento,
                       u.criado_em, u.atualizado_em
                FROM curriculo c
                INNER JOIN usuario u ON c.usuario_id = u.id
                WHERE u.id = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, usuarioId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    curriculos.add(mapearCurriculo(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar currículos do usuário ID: " + usuarioId);
        }

        return curriculos;
    }

    /**
     * Método que pega o curriculo que está relacionada com
     * a vaga
     *
     * @param idCandidatura id da candadidatura que será pega o curriculo
     * @return retorna um optional contendo ou VisualizarCurriculoResponse ou vazio
     */
    public Optional<VisualizarCurriculoResponse> pegarCurriculo(long idCandidatura) {
        String sql = """
                SELECT curriculo.id AS curriculo_id
                ,vaga.titulo AS titulo_vaga
                ,usuario.nome AS nome_usuario
                ,curriculo.formacao
                ,curriculo.escolaridade
                ,curriculo.descricao
                ,candidatura.estado
                FROM candidatura
                JOIN vaga ON candidatura.vaga_id = vaga.id
                JOIN curriculo ON candidatura.curriculo_id = curriculo.id
                JOIN usuario ON curriculo.usuario_id = usuario.id
                WHERE candidatura.id = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idCandidatura);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return
                            Optional.of(new VisualizarCurriculoResponse(
                                    rs.getLong("curriculo_id"),
                                    rs.getString("titulo_vaga"),
                                    rs.getString("nome_usuario"),
                                    rs.getString("formacao"),
                                    Escolaridade.valueOf(rs.getString("escolaridade")),
                                    rs.getString("descricao"),
                                    EstadoCandidatura.valueOf(rs.getString("estado")),
                                    idCandidatura
                            ));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar candidaturas por usuário: " + e.getMessage());
        }

        return Optional.empty();
    }

    private Curriculo mapearCurriculo(ResultSet rs) throws SQLException {
        Usuario usuario = mapearUsuario(rs);

        return new Curriculo(
                        rs.getLong("curriculo_id"),
                usuario,
                rs.getString("formacao"),
                Escolaridade.valueOf(rs.getString("escolaridade")),
                rs.getString("descricao")
                );
    }

    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        long id = rs.getLong("usuario_id");

        return new Usuario(id);
    }

    public boolean curriculoPertenceAoUsuario(long curriculoId, long usuarioId) {
        String sql = "SELECT COUNT(*) FROM curriculo WHERE id = ? AND usuario_id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, curriculoId);
            ps.setLong(2, usuarioId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao verificar a posse do currículo: " + e.getMessage());
        }
        return false;
    }
}
