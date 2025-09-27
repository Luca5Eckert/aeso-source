package com.aeso.source.infrastructure.util;

import java.util.List;
import java.util.Set;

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

    public static void imprimirListaSet(Set<String> listaSet) {

        if(listaSet.isEmpty()){
            System.out.println("| Lista Vazia");
            return;
        }

        int contador = 1;

        for(Object item : listaSet){
            System.out.println(" " + contador + " - " + item.toString());
            contador++;
        }

    }
}
