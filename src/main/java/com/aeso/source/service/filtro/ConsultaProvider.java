package com.aeso.source.service.filtro;

// package com.aeso.source.service.filtro;

import com.aeso.source.dto.filtro.Filtro;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Constrói uma ConsultaSpecification a partir de um objeto Filtro.
 * Traduz os critérios de filtro em cláusulas SQL dinâmicas.
 */
public class ConsultaProvider {

    public ConsultaSpecification criarConsulta(Filtro filtro) {
        if (filtro == null || filtro.filtros().isEmpty()) {
            return ConsultaSpecification.semFiltros();
        }

        var filtrosMap = filtro.filtros();

        StringBuilder joins = new StringBuilder();
        StringBuilder where = new StringBuilder();
        List<Object> params = new ArrayList<>();

        Set<String> tabelasJaAdicionadas = new HashSet<>();

        // Itera sobre cada TIPO de filtro (ex: "modelo_de_trabalho", "tag_valor")
        for (var entry : filtrosMap.entrySet()) {
            String tipoFiltro = entry.getKey();
            Set<String> valores = entry.getValue();

            if (valores == null || valores.isEmpty()) {
                continue; // Pula para o próximo filtro se não houver valores selecionados
            }

            // Adiciona "AND" antes de cada nova condição, exceto a primeira.
            if (where.length() > 0) {
                where.append(" AND ");
            }

            switch (tipoFiltro) {
                case "modelo_de_trabalho":
                    // Filtro direto na tabela 'vaga'. Não precisa de JOIN.
                    // Gera: v.modelo_de_trabalho IN (?, ?, ...)
                    where.append("v.modelo_de_trabalho IN (")
                            .append(gerarPlaceholders(valores.size()))
                            .append(")");
                    params.addAll(valores);
                    break;

                case "tipo_vaga":
                    // Filtro direto na tabela 'vaga'. Não precisa de JOIN.
                    // Gera: v.tipo_vaga IN (?, ?, ...)
                    where.append("v.tipo_vaga IN (")
                            .append(gerarPlaceholders(valores.size()))
                            .append(")");
                    params.addAll(valores);
                    break;

                case "empresa_id":
                    // Precisa de JOIN com a tabela 'empresa'.
                    if (tabelasJaAdicionadas.add("empresa")) { // .add() retorna true se o item não existia
                        joins.append(" INNER JOIN empresa e ON v.empresa_id = e.id ");
                    }
                    // Assumindo que os valores são os IDs da empresa.
                    // Gera: v.empresa_id IN (?, ?, ...)
                    where.append("v.empresa_id IN (")
                            .append(gerarPlaceholders(valores.size()))
                            .append(")");
                    // Converte os valores de String para Long para adicionar aos parâmetros
                    params.addAll(valores.stream().map(Long::parseLong).collect(Collectors.toList()));
                    break;

                case "tag_valor":
                    // Filtro mais complexo. Precisa de JOIN com a tabela 'requisitos'.
                    if (tabelasJaAdicionadas.add("requisitos")) {
                        joins.append(" INNER JOIN requisitos r ON v.id = r.vaga_id ");
                    }
                    // Gera: r.tag_valor IN (?, ?, ...)
                    // Isso busca vagas que tenham PELO MENOS UMA das tags selecionadas (lógica OU).
                    where.append("r.tag_valor IN (")
                            .append(gerarPlaceholders(valores.size()))
                            .append(")");
                    params.addAll(valores);
                    break;

                // Adicione outros cases para outros tipos de filtro aqui...
            }
        }

        // Retorna o objeto final com todas as partes da consulta.
        return new ConsultaSpecification(joins.toString(), where.toString(), params);
    }

    /**
     * Método auxiliar para gerar a quantidade correta de "?" para cláusulas IN.
     * Ex: para size = 3, retorna "?,?,?"
     */
    private String gerarPlaceholders(int size) {
        if (size <= 0) return "";
        return String.join(",", java.util.Collections.nCopies(size, "?"));
    }
}