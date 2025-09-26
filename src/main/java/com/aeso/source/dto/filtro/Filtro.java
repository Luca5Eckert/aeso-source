package com.aeso.source.dto.filtro;

import java.util.*;

public record Filtro(HashMap<String, List<String>> filtros) {

    public void adicionarFiltro(String chave, String valor){
        var filtroLista = filtros.getOrDefault(chave, new ArrayList<>());
        filtroLista.add(valor);
    }

    public void limparFiltro(){
        filtros.clear();
    }

    public List<String> pegarFiltrosDe(String chave){
        return filtros.get(chave);
    }

    public Set<Map.Entry<String, List<String>>> pegarIteracao(){
        return filtros.entrySet();
    }


    public Set<String> pegarTiposDeFiltro() {
        return filtros.keySet();
    }
}
