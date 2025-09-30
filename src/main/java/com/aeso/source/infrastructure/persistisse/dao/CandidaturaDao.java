package com.aeso.source.infrastructure.persistisse.dao;

import com.aeso.source.dto.candidatura.VisualizarCandidaturasRelacionadasResponse;
import com.aeso.source.exception.ConexaoException;
import com.aeso.source.infrastructure.conexao.Conexao;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.curriculo.enumerator.Escolaridade;
import com.aeso.source.model.empresa.Empresa; // NOVO: Import necessário
import com.aeso.source.model.usuario.Usuario;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.valueobject.Cpf;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.model.usuario.valueobject.Nome;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;

import java.sql.*;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CandidaturaDao {

    private static final String INSERT_SQL =
            "INSERT INTO candidatura (estado, vaga_id, curriculo_id) VALUES (?, ?, ?)";

    private static final String UPDATE_SQL =
            "UPDATE candidatura SET estado = ?, vaga_id = ?, curriculo_id = ? WHERE id = ?";

    private static final String DELETE_SQL =
            "DELETE FROM candidatura WHERE id = ?";

    private static final String BASE_SELECT =
            "SELECT " +
                    "c.id AS cand_id, c.estado AS cand_estado, " +
                    "v.id AS vaga_id_fk, v.titulo AS vaga_titulo, v.descricao AS vaga_descricao, v.modelo_de_trabalho, v.tipo_vaga, v.data_publicacao, v.aberta_ate, v.empresa_id, v.adiciona_por, v.atualizado_por, v.atualizado_em, " +
                    "cur.id AS curr_id_fk, cur.formacao, cur.escolaridade, cur.descricao AS curr_descricao, " +
                    "u.id AS u_id, u.nome AS u_nome, u.email AS u_email, u.senha AS u_senha, u.tipo AS u_tipo, u.data_nascimento AS u_data_nascimento, u.cpf AS u_cpf, u.criado_em AS u_criado_em, u.atualizado_em AS u_atualizado_em " +
                    "FROM candidatura c " +
                    "JOIN vaga v ON c.vaga_id = v.id " +
                    "JOIN curriculo cur ON c.curriculo_id = cur.id " +
                    "JOIN usuario u ON cur.usuario_id = u.id ";

    private static final String SELECT_BY_ID = BASE_SELECT + "WHERE c.id = ?";
    private static final String SELECT_BY_USUARIO = BASE_SELECT + "WHERE u.id = ?";


    public void adicionar(Candidatura candidatura) {
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, candidatura.getEstadoCandidatura().name());
            stmt.setLong(2, candidatura.getVaga().getId());
            stmt.setLong(3, candidatura.getCurriculo().getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new ConexaoException("Erro ao adicionar candidatura: " + e.getMessage());
        }
    }

    public Optional<Candidatura> buscarPorId(long id) {

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(SELECT_BY_ID)) {

            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearCandidaturaCompleta(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar candidatura por ID: " + e.getMessage());
        }
        return Optional.empty();
    }


    public List<Candidatura> buscarCandidaturasPorIdUsuario(long idUsuario) {
        List<Candidatura> candidaturas = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(SELECT_BY_USUARIO)) {

            stmt.setLong(1, idUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    candidaturas.add(mapearCandidaturaCompleta(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar candidaturas por ID de usuário: " + e.getMessage());
        }

        return candidaturas;
    }


    public void removerPorId(long id) {
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(DELETE_SQL)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao remover candidatura por ID: " + e.getMessage());
        }
    }


    public List<VisualizarCandidaturasRelacionadasResponse> pegarCandidaturasPorVaga(long idVaga) {
        List<VisualizarCandidaturasRelacionadasResponse> candidaturas = new ArrayList<>();

        String sql = """
            SELECT candidatura.id AS candidatura_id
            ,usuario.nome AS nome_candidato
            ,curriculo.escolaridade
            FROM candidatura
            JOIN curriculo ON candidatura.curriculo_id = curriculo.id
            JOIN usuario ON curriculo.usuario_id = usuario.id
            JOIN vaga ON candidatura.vaga_id = vaga.id
            WHERE vaga.id = ?
            """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idVaga);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    VisualizarCandidaturasRelacionadasResponse response =
                            new VisualizarCandidaturasRelacionadasResponse(
                                    rs.getLong("candidatura_id"),
                                    rs.getString("nome_candidato"),
                                    Escolaridade.valueOf(rs.getString("escolaridade"))
                            );
                    candidaturas.add(response);
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar candidaturas por vaga: " + e.getMessage());
        }
        return candidaturas;
    }



    public List<VisualizarCandidaturasRelacionadasResponse> pegarCandidaturasPorVaga(long idUsuario) {
        List<VisualizarCandidaturasRelacionadasResponse> candidaturas = new ArrayList<>();

        String sql = """
            SELECT candidatura.id AS candidatura_id
            ,usuario.nome AS nome_candidato
            ,curriculo.escolaridade
            FROM candidatura
            JOIN curriculo ON candidatura.curriculo_id = curriculo.id
            JOIN usuario ON curriculo.usuario_id = usuario.id
            WHERE usuario.id = ?
            """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    VisualizarCandidaturasRelacionadasResponse response =
                            new VisualizarCandidaturasRelacionadasResponse(
                                    rs.getLong("candidatura_id"),
                                    rs.getString("nome_candidato"),
                                    Escolaridade.valueOf(rs.getString("escolaridade"))
                            );
                    candidaturas.add(response);
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar candidaturas por vaga: " + e.getMessage());
        }
        return candidaturas;
    }


    public void salvar(Candidatura candidatura) {
        if (candidatura.getId() == 0) {
            throw new ConexaoException("O ID da candidatura não pode ser zero para atualizar.");
        }

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(UPDATE_SQL)) {

            stmt.setString(1, candidatura.getEstadoCandidatura().name());
            stmt.setLong(2, candidatura.getVaga().getId());
            stmt.setLong(3, candidatura.getCurriculo().getId());
            stmt.setLong(4, candidatura.getId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao salvar (atualizar) candidatura: " + e.getMessage());
        }
    }


    public boolean verificarSeUsuarioJaTemCandidaturaComVaga(long idVaga, long idUsuario) {
        String sql = """
        SELECT EXISTS (
            SELECT 1
            FROM candidatura c
            JOIN curriculo cur ON c.curriculo_id = cur.id
            WHERE cur.usuario_id = ? AND c.vaga_id = ?
        )
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idUsuario);
            ps.setLong(2, idVaga);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1);
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao verificar a candidatura no banco de dados: " + e.getMessage());
        }

        return false;
    }


    // --- MÉTODOS DE MAPEAMENTO ---

    private Candidatura mapearCandidaturaCompleta(ResultSet rs) throws SQLException {
        Vaga vaga = mapearVaga(rs);
        Curriculo curriculo = mapearCurriculo(rs);

        long id = rs.getLong("cand_id");
        EstadoCandidatura estado = EstadoCandidatura.valueOf(rs.getString("cand_estado"));

        return new Candidatura(id, curriculo, vaga, estado);
    }

    private Vaga mapearVaga(ResultSet rs) throws SQLException {
        long id = rs.getLong("vaga_id_fk");
        String titulo = rs.getString("vaga_titulo");
        String descricao = rs.getString("vaga_descricao");

        Timestamp dataPublicacaoTs = rs.getTimestamp("data_publicacao");
        LocalDateTime dataPublicacao = dataPublicacaoTs != null ? dataPublicacaoTs.toLocalDateTime() : null;

        java.sql.Date abertaAteSql = rs.getDate("aberta_ate");
        java.util.Date abertaAte = abertaAteSql != null ? new java.util.Date(abertaAteSql.getTime()) : null;

        ModeloDeTrabalho modelo = ModeloDeTrabalho.valueOf(rs.getString("modelo_de_trabalho"));
        TipoVaga tipo = TipoVaga.valueOf(rs.getString("tipo_vaga"));
        long adicionadoPor = rs.getLong("adiciona_por");

        Timestamp atualizadoEmTs = rs.getTimestamp("atualizado_em");
        LocalDateTime atualizadoEm = atualizadoEmTs != null ? atualizadoEmTs.toLocalDateTime() : null;


        long empresaId = rs.getLong("empresa_id");
        Empresa empresa = new Empresa();
        empresa.setId(empresaId);

        return new Vaga(
                id,
                descricao,
                titulo,
                abertaAte,
                empresa,
                modelo,
                tipo,
                null,
                adicionadoPor
        );
    }

    private Curriculo mapearCurriculo(ResultSet rs) throws SQLException {
        long id = rs.getLong("curr_id_fk");
        String formacao = rs.getString("formacao");
        Escolaridade escolaridade = Escolaridade.valueOf(rs.getString("escolaridade"));
        String descricao = rs.getString("curr_descricao");

        Usuario usuario = mapearUsuario(rs);

        return new Curriculo(
                id,
                usuario,
                formacao,
                escolaridade,
                descricao
        );
    }


    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        long id = rs.getLong("u_id");
        Nome nome = new Nome(rs.getString("u_nome"));
        Email email = new Email(rs.getString("u_email"));
        String senha = rs.getString("u_senha");
        TipoUsuario tipo = TipoUsuario.valueOf(rs.getString("u_tipo"));
        LocalDate dataNascimento = rs.getDate("u_data_nascimento").toLocalDate();
        Cpf cpf = new Cpf(rs.getString("u_cpf"));

        Timestamp criadoEmTs = rs.getTimestamp("u_criado_em");
        Instant criadoEm = criadoEmTs != null ? criadoEmTs.toInstant() : null;

        Timestamp atualizadoEmTs = rs.getTimestamp("u_atualizado_em");
        Instant atualizadoEm = atualizadoEmTs != null ? atualizadoEmTs.toInstant() : null;

        return new Usuario(id, nome, email, cpf, senha, tipo, dataNascimento, criadoEm, atualizadoEm);
    }
}