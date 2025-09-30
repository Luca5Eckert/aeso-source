package com.aeso.source.infrastructure.persistisse.dao;

import com.aeso.source.exception.ConexaoException;
import com.aeso.source.infrastructure.conexao.Conexao;
import com.aeso.source.model.tag.Tag;
import com.aeso.source.service.tag.port.TagRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TagDao {

    
    public void adicionar(Tag tag) {
        String sql = "INSERT INTO tag (valor) VALUES (?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tag.getValor());
            ps.executeUpdate();
        } catch (SQLException e) {
            // Em uma aplicação real, logar o erro ou lançar uma exceção de repositório
            throw new ConexaoException("Erro ao adicionar tag: " + e.getMessage());
        }
    }

    
    public Optional<Tag> buscarPeloValor(String valor) {
        String sql = "SELECT valor FROM tag WHERE valor = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, valor);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Tag(rs.getString("valor")));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar tag pelo valor: " + e.getMessage());
        }
        return Optional.empty();
    }

    
    public List<Tag> buscarTags() {
        List<Tag> tags = new ArrayList<>();
        String sql = "SELECT valor FROM tag";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tags.add(new Tag(rs.getString("valor")));
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar todas as tags: " + e.getMessage());
        }
        return tags;
    }

    
    public List<Tag> buscarTagsAssociadasPorUsuario(long idUsuario) {
        List<Tag> tags = new ArrayList<>();
        String sql = "SELECT t.valor FROM tag t JOIN usuario_tag ut ON t.valor = ut.tag_valor WHERE ut.usuario_id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    tags.add(new Tag(rs.getString("valor")));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar tags associadas ao usuário: " + e.getMessage());
        }
        return tags;
    }


    public List<Tag> buscarTagsPorVagaId(long vagaId) {
        List<Tag> requisitos = new ArrayList<>();
        // Junta as tabelas requisitos e tag para obter o valor de cada tag
        String sql = "SELECT t.valor FROM tag t INNER JOIN requisitos r ON t.valor = r.tag_valor WHERE r.vaga_id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, vagaId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    requisitos.add(new Tag(rs.getString("valor")));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar requisitos da vaga: " + e.getMessage());
        }
        return requisitos;
    }

    /**
     * Remove a associação entre uma tag específica e um usuário.
     * @param tagValor O valor da tag a ser desassociada.
     * @param idUsuario O ID do usuário.
     */
    public void deletarAssociacaoComUsuario(String tagValor, long idUsuario) {
        String sql = "DELETE FROM usuario_tag WHERE tag_valor = ? AND usuario_id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tagValor);
            ps.setLong(2, idUsuario);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao deletar associação entre tag e usuário: " + e.getMessage());
        }
    }

    /**
     * Adiciona uma nova associação entre uma tag e um usuário.
     * @param tagValor O valor da tag a ser associada.
     * @param idUsuario O ID do usuário.
     */
    public void adicionarAssociacaoTagUsuario(String tagValor, long idUsuario) {
        String sql = "INSERT INTO usuario_tag (tag_valor, usuario_id) VALUES (?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tagValor);
            ps.setLong(2, idUsuario);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao adicionar associação entre tag e usuário: " + e.getMessage());
        }
    }

    /**
     * Verifica se já existe uma associação entre uma tag e um usuário.
     * @param tagValor O valor da tag.
     * @param idUsuario O ID do usuário.
     * @return true se a relação existir, false caso contrário.
     */
    public boolean existeRelacaoEntreTagEUsuario(String tagValor, long idUsuario) {
        String sql = "SELECT 1 FROM usuario_tag WHERE tag_valor = ? AND usuario_id = ? LIMIT 1";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tagValor);
            ps.setLong(2, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao verificar relação entre tag e usuário: " + e.getMessage());
        }
    }
}