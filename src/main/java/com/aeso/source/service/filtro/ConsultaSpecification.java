package com.aeso.source.service.filtro;

// package com.aeso.source.service.filtro;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma consulta SQL dinâmica.
 * Contém os fragmentos da query (JOINs e WHERE) e os parâmetros
 * que serão usados em um PreparedStatement.
 */
public class ConsultaSpecification {

    private final String joins;
    private final String whereClause;
    private final List<Object> params;

    public ConsultaSpecification(String joins, String whereClause, List<Object> params) {
        this.joins = joins;
        this.whereClause = whereClause;
        this.params = params;
    }

    // Construtor para o caso de não haver filtros
    public static ConsultaSpecification semFiltros() {
        return new ConsultaSpecification("", "", new ArrayList<>());
    }

    public String getJoins() {
        return joins;
    }

    public String getWhereClause() {
        return whereClause;
    }

    public List<Object> getParams() {
        return params;
    }
}