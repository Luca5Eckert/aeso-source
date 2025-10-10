package com.aeso.source.exception;

import java.io.FileNotFoundException;
import java.io.IOException;

public class TratadorExcecoes {

    public static String tratarExcecao(Exception e) {

        StringBuilder erro = new StringBuilder("--------------------------------------------------------------------------------\n ");

        if (e instanceof NullPointerException) {
            erro.append("Falha interna. Um componente essencial do programa não foi carregado corretamente.");

        } else if (e instanceof IllegalArgumentException) {
            erro.append("Comando ou argumento inválido. Verifique os valores fornecidos. Use 'ajuda' para ver as opções.");

        } else if (e instanceof NumberFormatException) {
            erro.append("Formato de número inválido. Onde um número era esperado, um texto foi inserido.");

        } else if (e instanceof ArithmeticException) {
            erro.append("Operação matemática inválida (ex: divisão por zero).");

        } else if (e instanceof ArrayIndexOutOfBoundsException) {
            erro.append("Índice fora do limite. Você tentou acessar um item que não existe na lista.");

        } else if (e instanceof IllegalStateException) {
            erro.append("Ação não permitida no momento. Talvez você precise executar outro comando antes (ex: 'conectar' ou 'abrir arquivo').");

        } else if (e instanceof ClassCastException) {
            erro.append("Falha interna do sistema (conversão de tipo inválida). Se o erro persistir, contate o suporte.");

        } else if (e instanceof FileNotFoundException) {
            erro.append("Arquivo não encontrado. Verifique se o nome e o caminho do arquivo estão corretos.");

        } else if (e instanceof IOException) {
            erro.append("Falha de leitura/escrita. Verifique as permissões do arquivo/pasta ou se o disco está cheio.");

        } else if (e instanceof RuntimeException){
            erro.append(e.getMessage());
        } else {
            erro.append("Erro critico");
        }

        erro.append("\n--------------------------------------------------------------------------------");

        return erro.toString();

    }
}