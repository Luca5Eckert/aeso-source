package com.aeso.source.infrastructure.persistisse.dao;

import com.aeso.source.exception.ConexaoException;
import com.aeso.source.infrastructure.conexao.Conexao;
import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.empresa.valueobject.Nome;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmpresaDao {

    public Empresa adicionar(Empresa empresa) {
        String sql = "INSERT INTO empresa (nome, localizacao) VALUES (?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, empresa.getNome().value());
            ps.setString(2, empresa.getLocalizacao());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return new Empresa(rs.getLong(1), empresa.getNome(), empresa.getLocalizacao());
                }
            }
            throw new ConexaoException("Falha ao recuperar o ID da empresa inserida");
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao adicionar empresa");
        }
    }

    public Optional<Empresa> buscarPorNome(String nome) {
        String sql = "SELECT * FROM empresa WHERE nome = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearEmpresa(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar empresa por nome");
        }
        return Optional.empty();
    }

    public Optional<Empresa> buscarPorId(long id) {
        String sql = "SELECT * FROM empresa WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearEmpresa(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar empresa por id");
        }
        return Optional.empty();
    }

    public void deletarPorId(long id) {
        String sql = "DELETE FROM empresa WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao deletar empresa por id");
        }
    }

    public void deletarPorNome(String nome) {
        String sql = "DELETE FROM empresa WHERE nome = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao deletar empresa por nome");
        }
    }

    public void atualizar(Empresa empresa) {
        String sql = "UPDATE empresa SET nome = ?, localizacao = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empresa.getNome().value());
            ps.setString(2, empresa.getLocalizacao());
            ps.setLong(3, empresa.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao atualizar empresa");
        }
    }

    public List<Empresa> buscarEmpresas() {
        List<Empresa> empresas = new ArrayList<>();
        String sql = "SELECT * FROM empresa";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                empresas.add(mapearEmpresa(rs));
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar empresas");
        }
        return empresas;
    }

    public List<Empresa> buscarEmpresas(int limit, int offset) {
        List<Empresa> empresas = new ArrayList<>();
        String sql = "SELECT * FROM empresa LIMIT ? OFFSET ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);
            ps.setInt(2, offset);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    empresas.add(mapearEmpresa(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar empresas");
        }
        return empresas;
    }

    public List<Empresa> pegarEmpresaIdUsuario(long id) {
        List<Empresa> empresas = new ArrayList<>();
        String sql = """
        SELECT e.* 
        FROM empresa e
        INNER JOIN usuario u ON u.empresa_id = e.id
        WHERE u.id = ?
    """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    empresas.add(mapearEmpresa(rs));
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar empresas associadas ao usuário de id " + id);
        }

        return empresas;
    }

    private Empresa mapearEmpresa(ResultSet rs) throws SQLException {
        long id = rs.getLong("id");
        Nome nome = new Nome(rs.getString("nome"));
        String localizacao = rs.getString("localizacao");
        return new Empresa(id, nome, localizacao);
    }

    /**
     * Verifica se um usuário está associado a uma determinada empresa,
     * consultando a tabela de junção 'usuario_empresa'.
     *
     * @param idUsuario O ID do usuário (recrutador) a ser verificado.
     * @param idEmpresa O ID da empresa.
     * @return true se a associação existir, false caso contrário.
     */
    public boolean existeUsuarioEmEmpresa(long idUsuario, long idEmpresa) {
        String sql = "SELECT COUNT(*) FROM usuario_empresa WHERE usuario_id = ? AND empresa_id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idUsuario);
            ps.setLong(2, idEmpresa);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao verificar a associação entre usuário e empresa: " + e.getMessage());
        }
        return false;
    }
}

