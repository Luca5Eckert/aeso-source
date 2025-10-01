package com.aeso.source.dto.filtro;

import com.aeso.source.view.filtro.FiltroParaApagar;

import java.util.*;

public record Filtro(HashMap<String, Set<String>> filtros) {



    public void adicionarFiltro(String chave, String valor){
        verificarSeContemChave(chave);

        var filtroLista = filtros.get(chave);

        if(filtroLista.contains(valor)) throw new RuntimeException("| Filtro já adicionado");

        filtroLista.add(valor);
    }

    public void limparFiltro(){
        filtros.clear();
    }

    public List<String> pegarFiltrosDe(String chave){
        verificarSeContemChave(chave);
        return filtros.get(chave).stream().toList();
    }

    public Set<Map.Entry<String, Set<String>>> pegarIteracao(){
        return filtros.entrySet();
    }

    public List<FiltroParaApagar> pegarListaPlana(){
        if(filtros.isEmpty()){
            return null;
        }

        List<FiltroParaApagar> listaParaApagar = new ArrayList<>();
        for (Map.Entry<String, Set<String>> entry : pegarIteracao()) {
            String chave = entry.getKey();
            for (String valor : entry.getValue()) {
                listaParaApagar.add(new FiltroParaApagar(chave, valor));
            }
        }

        return listaParaApagar;
    }

    public Set<String> pegarTiposDeFiltro() {
        return filtros.keySet();
    }

    public void removerFiltro(String chave, String valor) {
        filtros.get(chave).remove(valor);
    }


    private void verificarSeContemChave(String chave){
        if(!filtros.containsKey(chave)) {
            filtros.put(chave, new HashSet<>());
        }
    }

    public void removerFiltroChave(String chave) {
        filtros.remove(chave);
    }
}
