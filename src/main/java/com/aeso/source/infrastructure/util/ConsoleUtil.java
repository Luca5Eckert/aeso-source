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
            System.out.println("" + contador + " - " + item.toString());
            contador++;
        }

    }

    public static void imprimirListaSet(Set<String> listaSet) {

    }

    public static String formatarTexto(String texto, int inicioPrimeira, int limite) {
        if (texto == null || texto.isEmpty()) return "";

        StringBuilder resultado = new StringBuilder();
        int indice = 0;
        int indentacao = inicioPrimeira;

        while (indice < texto.length()) {
            if (indice > 0) {
                resultado.append("\n");
                indentacao = 1;
            }

            resultado.append(" ");

            int fim = Math.min(indice + (limite - indentacao), texto.length());

            String corte = fim+1 < texto.length() && (texto.charAt(fim) != ' '  && texto.charAt(fim+1) != ' ' ) ? "-" : " ";

            resultado.append(texto, indice, fim);
            resultado.append(corte);
            indice = fim;
        }

        return resultado.toString();
    }

}
