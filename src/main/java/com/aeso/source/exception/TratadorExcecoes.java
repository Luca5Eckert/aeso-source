package com.aeso.source.exception;

import java.io.FileNotFoundException;
import java.io.IOException;

public class TratadorExcecoes {

    public static String tratarExcecao(Exception e) {

        if (e instanceof NullPointerException) {
            return "Falha interna. Um componente essencial do programa não foi carregado corretamente.";

        } else if (e instanceof IllegalArgumentException) {
            return "Comando ou argumento inválido. Verifique os valores fornecidos. Use 'ajuda' para ver as opções.";

        } else if (e instanceof NumberFormatException) {
            return "Formato de número inválido. Onde um número era esperado, um texto foi inserido.";

        } else if (e instanceof ArithmeticException) {
            return "Operação matemática inválida (ex: divisão por zero).";

        } else if (e instanceof ArrayIndexOutOfBoundsException) {
            return "Índice fora do limite. Você tentou acessar um item que não existe na lista.";

        } else if (e instanceof IllegalStateException) {
            return "Ação não permitida no momento. Talvez você precise executar outro comando antes (ex: 'conectar' ou 'abrir arquivo').";

        } else if (e instanceof ClassCastException) {
            return "Falha interna do sistema (conversão de tipo inválida). Se o erro persistir, contate o suporte.";

        } else if (e instanceof FileNotFoundException) {
            return "Arquivo não encontrado. Verifique se o nome e o caminho do arquivo estão corretos.";

        } else if (e instanceof IOException) {
            return "Falha de leitura/escrita. Verifique as permissões do arquivo/pasta ou se o disco está cheio.";

        } else if (e instanceof RuntimeException){
            return e.getMessage();
        } else {
            return "Erro critico";
        }

    }
}