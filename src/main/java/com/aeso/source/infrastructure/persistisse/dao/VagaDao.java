package com.aeso.source.infrastructure.persistisse.dao;

import com.aeso.source.infrastructure.conexao.conexao;
import com.aeso.source.model.vaga.Vaga;

import java.sql.Connection;
import java.sql.SQLException;

public class VagaDao {

    public void adicionar(Vaga vaga) {
        String sqlVaga = "INSERT INTO vaga (descricao, data_publicacao, aberta_ate, modelo_de_trabalho, tipo_vaga, adiciona_por, atualizado_por, empresa_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String sqlRequisito = "INSERT INTO requisitos (vaga_id, tag_valor) VALUES (?, ?)";


    }
}
