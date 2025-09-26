package com.aeso.source.infrastructure.util;

import com.aeso.source.dto.vaga.VagaResponse;

import java.util.List;

public class ConsoleUtil {
    public static void imprimirLista(List<?> lista) {

        if(lista.isEmpty()){
            System.out.println("| Lista Vazia");
            return;
        }

        int contador = 1;

        for(Object item : lista){
            System.out.println(" " + contador + " - " + item.toString());
            contador++;
        }

    }

    public static void imprimirListaSet() {
    }
}
