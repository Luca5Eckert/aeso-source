package com.aeso.source.infrastructure.persistisse.dao;

import com.aeso.source.exception.ConexaoException;
import com.aeso.source.infrastructure.conexao.Conexao;
import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.tag.Tag;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VagaDao {

    private final EmpresaDao empresaDao = new EmpresaDao();
    private final TagDao tagDao = new TagDao();

    public void adicionar(Vaga vaga) {
        // Corrigindo nomes de colunas como 'adiciona_por'
        String sqlVaga = "INSERT INTO vaga (titulo, descricao, data_publicacao, aberta_ate, empresa_id, modelo_de_trabalho, tipo_vaga, adiciona_por) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        // Tabela de junção correta é 'requisitos'
        String sqlRequisito = "INSERT INTO requisitos (vaga_id, tag_valor) VALUES (?, ?)";

        Connection conn = null;
        try {
            conn = Conexao.conectar();
            conn.setAutoCommit(false); // Inicia transação

            try (PreparedStatement psVaga = conn.prepareStatement(sqlVaga, Statement.RETURN_GENERATED_KEYS)) {
                psVaga.setString(1, vaga.getTitulo());
                psVaga.setString(2, vaga.getDescricao());
                psVaga.setTimestamp(3, Timestamp.valueOf(vaga.getDataPublicacao())); // Ajustado para LocalDateTime
                psVaga.setDate(4, new java.sql.Date(vaga.getAbertaAte().getTime()));
                psVaga.setLong(5, vaga.getEmpresa().getId());
                psVaga.setString(6, vaga.getModeloDeTrabalho().name());
                psVaga.setString(7, vaga.getTipoVaga().name());
                psVaga.setLong(8, vaga.getAdicionadoPor());

                psVaga.executeUpdate();

                try (ResultSet generatedKeys = psVaga.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        vaga.setId(generatedKeys.getLong(1));
                    } else {
                        throw new SQLException("Falha ao obter o ID da vaga.");
                    }
                }
            }

            // Adiciona as tags/requisitos
            try (PreparedStatement psRequisito = conn.prepareStatement(sqlRequisito)) {
                for (Tag requisito : vaga.getRequisitos()) {
                    // Garante que a tag exista antes de criar a relação
                    tagDao.adicionar(requisito);
                    psRequisito.setLong(1, vaga.getId());
                    psRequisito.setString(2, requisito.getValor()); // usa o valor da tag
                    psRequisito.addBatch();
                }
                psRequisito.executeBatch();
            }

            conn.commit();

        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                // Logar erro do rollback
            }
            throw new ConexaoException("Erro ao adicionar vaga: " + e.getMessage());
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                // Logar erro ao fechar conexão
            }
        }
    }

    /**
     * Busca uma vaga pelo seu ID.
     */
    public Optional<Vaga> buscarPorId(long id) {
        String sql = "SELECT * FROM vaga WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearVaga(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar vaga por ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    // ... Implementações de deletar, atualizar, e buscarTodas seguiriam o mesmo padrão de correção ...


    private Vaga mapearVaga(ResultSet rs) throws SQLException {
        Vaga vaga = new Vaga();
        long vagaId = rs.getLong("id");
        vaga.setId(vagaId);

        vaga.setDescricao(rs.getString("descricao"));

        // Correção de data_publicacao para timestamp
        vaga.setDataPublicacao(rs.getTimestamp("data_publicacao").toLocalDateTime());
        vaga.setAbertaAte(rs.getDate("aberta_ate"));
        vaga.setModeloDeTrabalho(ModeloDeTrabalho.valueOf(rs.getString("modelo_de_trabalho")));
        vaga.setTipoVaga(TipoVaga.valueOf(rs.getString("tipo_vaga")));
        vaga.setAdicionadoPor(rs.getLong("adiciona_por"));

        Timestamp atualizadoEmTs = rs.getTimestamp("atualizado_em");
        if (atualizadoEmTs != null) {
            vaga.setAtualizadoEm(atualizadoEmTs.toLocalDateTime());
        }

        // Busca os objetos relacionados
        long empresaId = rs.getLong("empresa_id");
        Empresa empresa = empresaDao.buscarPorId(empresaId)
                .orElseThrow(() -> new SQLException("Dependência não encontrada: Empresa com ID " + empresaId));
        vaga.setEmpresa(empresa);

        // Usa o TagDao para buscar os requisitos
        List<Tag> requisitos = tagDao.buscarTagsPorVagaId(vagaId);
        vaga.setRequisitos(requisitos);

        return vaga;
    }
}