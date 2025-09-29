package com.aeso.source.infrastructure.persistisse.dao;

import com.aeso.source.exception.ConexaoException;
import com.aeso.source.infrastructure.conexao.Conexao;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.candidatura.Candidatura;
import com.aeso.source.model.candidatura.enumerator.EstadoCandidatura;
import com.aeso.source.model.curriculo.Curriculo;
import com.aeso.source.model.empresa.Empresa;
import com.aeso.source.model.empresa.valueobject.Nome;
import com.aeso.source.model.tag.Tag;
import com.aeso.source.model.vaga.Vaga;
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;
import com.aeso.source.service.filtro.ConsultaSpecification;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VagaDao {

    private final EmpresaDao empresaDao;
    private final TagDao tagDao;


    public VagaDao(){
        this.empresaDao = new EmpresaDao();
        this.tagDao = new TagDao();
    }

    public void adicionar(Vaga vaga) {

        String sqlVaga = """
                INSERT INTO vaga
                (titulo, descricao, data_publicacao, aberta_ate, empresa_id, modelo_de_trabalho, tipo_vaga, adiciona_por)\s
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;
        String sqlRequisito = """
                INSERT INTO requisitos
                (vaga_id, tag_valor)
                VALUES (?, ?)
                """;

        Connection conn = null;
        try {
            conn = Conexao.conectar();
            conn.setAutoCommit(false);

            try (PreparedStatement psVaga = conn.prepareStatement(sqlVaga, Statement.RETURN_GENERATED_KEYS)) {
                psVaga.setString(1, vaga.getTitulo());
                psVaga.setString(2, vaga.getDescricao());
                psVaga.setTimestamp(3, Timestamp.valueOf(vaga.getDataPublicacao()));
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


            try (PreparedStatement psRequisito = conn.prepareStatement(sqlRequisito)) {
                for (Tag requisito : vaga.getRequisitos()) {
                    // Garante que a tag exista antes de criar a relação
                    tagDao.adicionar(requisito);
                    psRequisito.setLong(1, vaga.getId());
                    psRequisito.setString(2, requisito.getValor());
                    psRequisito.addBatch();
                }
                psRequisito.executeBatch();
            }

            conn.commit();

        } catch (SQLException e) {
            throw new ConexaoException("Erro ao se conectar no banco de dados");
        }
    }


    public Optional<Vaga> buscarPorId(long id) {
        // SQL Otimizado: Junta vaga, empresa e requisitos em uma única consulta.
        // Usamos LEFT JOIN para requisitos, garantindo que a vaga seja retornada
        // mesmo que ela não tenha nenhum requisito cadastrado.
        String sql = """
            SELECT
                v.id AS vaga_id, v.titulo, v.descricao, v.data_publicacao, v.aberta_ate,
                v.modelo_de_trabalho, v.tipo_vaga, v.adiciona_por, v.atualizado_em,
                e.id AS empresa_id, e.nome AS empresa_nome,
                r.tag_valor
            FROM
                vaga v
            INNER JOIN
                empresa e ON v.empresa_id = e.id
            LEFT JOIN
                requisitos r ON v.id = r.vaga_id
            WHERE
                v.id = ?
            """;

        Vaga vaga = null;
        List<Tag> requisitos = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    if (vaga == null) {
                        vaga = new Vaga();
                        vaga.setId(rs.getLong("vaga_id"));
                        vaga.setTitulo(rs.getString("titulo"));
                        vaga.setDescricao(rs.getString("descricao"));
                        vaga.setDataPublicacao(rs.getTimestamp("data_publicacao").toLocalDateTime());
                        vaga.setAbertaAte(rs.getDate("aberta_ate"));
                        vaga.setModeloDeTrabalho(ModeloDeTrabalho.valueOf(rs.getString("modelo_de_trabalho")));
                        vaga.setTipoVaga(TipoVaga.valueOf(rs.getString("tipo_vaga")));
                        vaga.setAdicionadoPor(rs.getLong("adiciona_por"));

                        Timestamp atualizadoEmTs = rs.getTimestamp("atualizado_em");
                        if (atualizadoEmTs != null) {
                            vaga.setAtualizadoEm(atualizadoEmTs.toLocalDateTime());
                        }

                        Empresa empresa = new Empresa();
                        empresa.setId(rs.getLong("empresa_id"));
                        empresa.setNome(new Nome(rs.getString("empresa_nome")));

                        vaga.setEmpresa(empresa);
                    }

                    // Para cada linha, verificamos se existe um requisito (tag_valor não é nulo)
                    String tagValor = rs.getString("tag_valor");
                    if (tagValor != null) {
                        requisitos.add(new Tag(tagValor));
                    }
                }
            }
        } catch (SQLException e) {

            throw new ConexaoException("Erro ao buscar vaga por ID no banco de dados: " + e.getMessage());
        }

        // Se a vaga foi encontrada (não é mais nula), associamos a lista de requisitos
        if (vaga != null) {
            vaga.setRequisitos(requisitos);
        }

        return Optional.ofNullable(vaga);
    }

    public void deletar(long id) {
        String sqlRequisitos = """
                DELETE FROM requisitos
                WHERE vaga_id = ?
                """;

        String sqlVaga = """
                DELETE FROM vaga
                WHERE id = ?
                """;

        Connection conn = null;
        try {
            conn = Conexao.conectar();
            conn.setAutoCommit(false);

            // 1. Deleta as dependências na tabela de junção 'requisitos'
            try (PreparedStatement psReq = conn.prepareStatement(sqlRequisitos)) {
                psReq.setLong(1, id);
                psReq.executeUpdate();
            }

            try (PreparedStatement psVaga = conn.prepareStatement(sqlVaga)) {
                psVaga.setLong(1, id);
                int affectedRows = psVaga.executeUpdate();
                if (affectedRows == 0) {
                    throw new SQLException("Não foi possível deletar, nenhuma vaga com o ID " + id + " foi encontrada.");
                }
            }

            conn.commit();
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao se conectar no banco de dados");

        }
    }

    public List<Candidatura> buscarPorVaga(Vaga vaga) {
        List<Candidatura> candidaturas = new ArrayList<>();
        String sql = "SELECT id, estado, curriculo_id FROM candidatura WHERE vaga_id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, vaga.getId());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    String estadoStr = rs.getString("estado");
                    EstadoCandidatura estado = EstadoCandidatura.valueOf(estadoStr);
                    long curriculoId = rs.getLong("curriculo_id");
                    Curriculo curriculo = new Curriculo();
                    Candidatura candidatura = new Candidatura(id, curriculo, vaga, estado);
                    candidaturas.add(candidatura);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar candidaturas por vaga", e);
        }
    }

    public List<Vaga> listarTodas() {
        List<Vaga> vagas = new ArrayList<>();
        String sql = """           
                SELECT DISTINCT v.titulo
                , v.id
                , e.nome empresa_nome
                FROM vaga v
                JOIN empresa e ON e.id = v.empresa_id
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                long idVaga = rs.getLong("id");
                String titulo = rs.getString("titulo");
                String nomeEmpresa = rs.getString("empresa_nome");

                Nome nome = new Nome(nomeEmpresa);
                Empresa empresa = new Empresa();
                empresa.setNome(nome);

                Vaga vaga = new Vaga();
                vaga.setId(idVaga);
                vaga.setTitulo(titulo);
                vaga.setEmpresa(empresa);

                vagas.add(vaga);
            }

        } catch (SQLException e) {
            throw new ConexaoException("Erro ao se conectar no banco de dados");
        }
        return vagas;
    }

    public void atualizar(Vaga vaga) {
        String sqlVaga = """
                UPDATE vaga 
                SET titulo = ?
                , descricao = ?
                , aberta_ate = ?
                , empresa_id = ?
                , modelo_de_trabalho = ?
                , tipo_vaga = ?
                , atualizado_em = CURRENT_TIMESTAMP
                , atualizado_por = ? WHERE id = ?
                """;
        String sqlDeleteRequisitos = "DELETE FROM requisitos WHERE vaga_id = ?";
        String sqlInsertRequisitos = "INSERT INTO requisitos (vaga_id, tag_valor) VALUES (?, ?)";

        Connection conn = null;
        try {
            conn = Conexao.conectar();
            conn.setAutoCommit(false);

            // 1. Atualiza os dados principais na tabela 'vaga'
            try (PreparedStatement ps = conn.prepareStatement(sqlVaga)) {
                ps.setString(1, vaga.getTitulo());
                ps.setString(2, vaga.getDescricao());
                ps.setDate(3, new java.sql.Date(vaga.getAbertaAte().getTime()));
                ps.setLong(4, vaga.getEmpresa().getId());
                ps.setString(5, vaga.getModeloDeTrabalho().name());
                ps.setString(6, vaga.getTipoVaga().name());
                ps.setLong(7, vaga.getAdicionadoPor()); // Idealmente, seria um "atualizadoPor"
                ps.setLong(8, vaga.getId());
                ps.executeUpdate();
            }

            // 2. Remove todos os requisitos antigos para evitar inconsistências
            try(PreparedStatement psDelete = conn.prepareStatement(sqlDeleteRequisitos)) {
                psDelete.setLong(1, vaga.getId());
                psDelete.executeUpdate();
            }

            // 3. Insere a nova lista de requisitos
            try(PreparedStatement psInsert = conn.prepareStatement(sqlInsertRequisitos)) {
                for (Tag requisito : vaga.getRequisitos()) {
                    psInsert.setLong(1, vaga.getId());
                    psInsert.setString(2, requisito.getValor());
                    psInsert.addBatch();
                }
                psInsert.executeBatch();
            }

            conn.commit();

        } catch (SQLException e) {
            throw new ConexaoException("Erro ao se conectar no banco de dados");
        }
    }


    public List<Vaga> listarVagaPorEmpresa() {
        String sql = """
                SELECT vaga.titulo AS titulo_vaga
                ,empresa.nome AS nome_empresa 
                FROM vaga JOIN empresa ON vaga.empresa_id = empresa.id;
                """;

        List<Vaga> vagas = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String tituloVaga = rs.getString("titulo_vaga");
                String nomeEmpresa = rs.getString("nome_empresa");

                Empresa empresa = new Empresa();
                empresa.setNome(new Nome(nomeEmpresa));
                Vaga vaga = new Vaga();
                vaga.setTitulo(tituloVaga);
                vaga.setEmpresa(empresa);
                vagas.add(vaga);
            }

            return vagas;

        } catch (SQLException e) {
            throw new ConexaoException("Erro ao listar vagas por empresa: " + e.getMessage());
        }
    }

    public List<Vaga> pegarVagasComFiltro(ConsultaSpecification spec) {
        // 1. Comece com a base da sua query.
        String baseQuery = """
                SELECT DISTINCT v.titulo
                , v.id,
                e.nome empresa_nome
                FROM vaga v
                JOIN empresa e ON e.id = v.empresa_id
                """;

        // 2. Anexe os JOINs e o WHERE gerados dinamicamente.
        String finalQuery = baseQuery + spec.getJoins() + " WHERE " + spec.getWhereClause();

        // Se não houver cláusula WHERE, removemos o "WHERE" adicionado.
        if (spec.getWhereClause().isEmpty()) {
            finalQuery = baseQuery + spec.getJoins();
        }

        List<Vaga> vagas = new ArrayList<>();

        try (Connection conn = Conexao.conectar(); //
             PreparedStatement stmt = conn.prepareStatement(finalQuery)) {

            // 3. Preencha os parâmetros do PreparedStatement de forma segura.
            List<Object> params = spec.getParams();
            for (int i = 0; i < params.size(); i++) {
                // O índice do PreparedStatement começa em 1.
                stmt.setObject(i + 1, params.get(i));
            }


            // 4. Execute a query e processe os resultados.
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                   long idVaga = rs.getLong("id");
                   String titulo = rs.getString("titulo");
                   String nomeEmpresa = rs.getString("empresa_nome");

                   Nome nome = new Nome(nomeEmpresa);
                   Empresa empresa = new Empresa();
                   empresa.setNome(nome);

                   Vaga vaga = new Vaga();
                   vaga.setId(idVaga);
                   vaga.setTitulo(titulo);
                   vaga.setEmpresa(empresa);

                    vagas.add(vaga);
                }

            }

        } catch (SQLException e) {
            throw new ConexaoException("Erro ao se conectar no banco de dados: " + e.getMessage());
        }

        return vagas;
    }

    public List<Vaga> pegarVagasPorRecrutador(long idSessao) {
        List<Vaga> vagas = new ArrayList<>();
        String sql = """
                SELECT vaga.id
                ,vaga.titulo
                ,empresa.nome AS nome_empresa
                FROM vaga
                JOIN empresa ON vaga.empresa_id = empresa.id
                JOIN usuario_empresa ON empresa.id = usuario_empresa.empresa_id
                WHERE usuario_empresa.usuario_id = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idSessao);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Vaga vaga = new Vaga();
                    vaga.setId(rs.getLong("id"));
                    vaga.setTitulo(rs.getString("titulo"));
                    Nome nome = new Nome(rs.getString("nome_empresa"));
                    Empresa empresa  = new Empresa(nome);

                    vaga.setEmpresa(empresa);
                    vagas.add(vaga);
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar vagas por recrutador: " + e.getMessage());
        }
import com.aeso.source.model.empresa.valueobject.Nome;
            throw new ConexaoException("Erro ao se conectar no banco de dados");
    public List<Vaga> listarVagaPorEmpresa() {
        String sql = """
                SELECT vaga.titulo AS titulo_vaga
                ,empresa.nome AS nome_empresa 
                FROM vaga JOIN empresa ON vaga.empresa_id = empresa.id;
                """;

        List<Vaga> vagas = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String tituloVaga = rs.getString("titulo_vaga");
                String nomeEmpresa = rs.getString("nome_empresa");

                Empresa empresa = new Empresa();
                empresa.setNome(new Nome(nomeEmpresa));
                Vaga vaga = new Vaga();
                vaga.setTitulo(tituloVaga);
                vaga.setEmpresa(empresa);
                vagas.add(vaga);
            }

            return vagas;

        } catch (SQLException e) {
            throw new ConexaoException("Erro ao listar vagas por empresa: " + e.getMessage());
        }
    }
        return vagas;
    }

    public List<Vaga> pegarVagasPorRecrutador(long idSessao) {
        List<Vaga> vagas = new ArrayList<>();
        String sql = """
                SELECT vaga.id
                ,vaga.titulo
                ,empresa.nome AS nome_empresa
                FROM vaga
                JOIN empresa ON vaga.empresa_id = empresa.id
                JOIN usuario_empresa ON empresa.id = usuario_empresa.empresa_id
                WHERE usuario_empresa.usuario_id = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idSessao);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Vaga vaga = new Vaga();
                    vaga.setId(rs.getLong("id"));
                    vaga.setTitulo(rs.getString("titulo"));
                    Nome nome = new Nome(rs.getString("nome_empresa"));
                    Empresa empresa  = new Empresa(nome);

                    vaga.setEmpresa(empresa);
                    vagas.add(vaga);
                }
            }
        } catch (SQLException e) {
            throw new ConexaoException("Erro ao buscar vagas por recrutador: " + e.getMessage());
        }
        return vagas;
    }


}