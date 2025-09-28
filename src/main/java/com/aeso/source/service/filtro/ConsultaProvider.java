package com.aeso.source.service.filtro;

import com.aeso.source.dto.filtro.Filtro;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Constrói uma ConsultaSpecification a partir de um objeto Filtro.
 * Traduz os critérios de filtro em cláusulas SQL dinâmicas e seguras.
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

        for (var entry : filtrosMap.entrySet()) {
            String tipoFiltro = entry.getKey();
            Set<String> valores = entry.getValue();

            if (valores == null || valores.isEmpty()) {
                continue;
            }

            if (where.length() > 0) {
                where.append(" AND ");
            }

            switch (tipoFiltro) {
                case "modelo_de_trabalho":
                    where.append("v.modelo_de_trabalho IN (")
                            .append(gerarPlaceholders(valores.size()))
                            .append(")");
                    params.addAll(valores);
                    break;

                case "tipo_vaga":
                    where.append("v.tipo_vaga IN (")
                            .append(gerarPlaceholders(valores.size()))
                            .append(")");
                    params.addAll(valores);
                    break;

                case "empresa_id": // A chave usada no Filtro
                    // 1. Adiciona o JOIN com a tabela 'empresa'
                    if (tabelasJaAdicionadas.add("empresa")) {
                        joins.append(" INNER JOIN empresa e ON v.empresa_id = e.id ");
                    }

                    // 2. Adiciona a condição WHERE para filtrar pelo NOME da empresa
                    where.append("e.nome IN (")
                            .append(gerarPlaceholders(valores.size()))
                            .append(")");

                    // 3. Adiciona os nomes das empresas aos parâmetros
                    params.addAll(valores);
                    break;

                case "tag_valor":
                    if (tabelasJaAdicionadas.add("requisitos")) {
                        joins.append(" INNER JOIN requisitos r ON v.id = r.vaga_id ");
                    }
                    where.append("r.tag_valor IN (")
                            .append(gerarPlaceholders(valores.size()))
                            .append(")");
                    params.addAll(valores);
                    break;

                default:
                    // Se um filtro for adicionado mas não tiver um case aqui, ele será ignorado.
                    // Isso evita o erro de "AND AND", mas é bom logar um aviso.
                    // Para remover o "AND" extra, podemos refatorar um pouco, mas por enquanto isso funciona.
                    // Vamos remover o "AND" extra se a condição não for adicionada.
                    if (where.toString().endsWith(" AND ")) {
                        where.setLength(where.length() - 5);
                    }
                    System.out.println("AVISO: Filtro do tipo '" + tipoFiltro + "' não possui implementação no ConsultaProvider e foi ignorado.");
                    break;
            }
        }

        return new ConsultaSpecification(joins.toString(), where.toString(), params);
    }

    private String gerarPlaceholders(int size) {
        if (size <= 0) return "";
        return String.join(",", java.util.Collections.nCopies(size, "?"));
    }
}