package com.aeso.source.view.menu.autenticacao;

import com.aeso.source.controller.AutenticacaoController;
import com.aeso.source.dto.autenticacao.UsuarioCadastrarRequest;
import com.aeso.source.infrastructure.util.beans.AutenticacaoBeansUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.menu.Menu;
import com.aeso.source.view.menu.MenuGeral;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class MenuCadastro extends Menu {

    private final AutenticacaoController autenticacaoController;

    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String FORMATO_DISPLAY = "dd/MM/yyyy";

    public MenuCadastro(Leitor leitor, AutenticacaoController autenticacaoController) {
        super(leitor);
        this.autenticacaoController = autenticacaoController;
    }

    @Override
    public void executarMenu() {
        var usuarioCadastrarRequest = chamarMenu();

        if(usuarioCadastrarRequest == null) {
            System.out.println("| Cancelando cadastro.. ");
            setProximoMenu(new MenuGeral(getLeitor()));
            return;
        }

        autenticacaoController.cadastrar(usuarioCadastrarRequest);

        System.out.println("| Usuário Cadastrado ");

        System.out.println("--------------------------------------------------------------------------------");

        setProximoMenu(new MenuGeral(getLeitor()));

    }

    private UsuarioCadastrarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                               MENU CADASTRO");
        System.out.println("--------------------------------------------------------------------------------");

        System.out.println(" Insira os dados para cadastrar se: ( digite 0 para sair )");
        System.out.print("\n Nome: ");
        String nome = getLeitor().nextLine();

        if(nome.equals("0")) return null;

        System.out.print(" Email: ");
        String email = getLeitor().nextLine();

        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.println(" Instruções para senha: ");
        System.out.println("  * Precisa conter 1 letra maiúscula");
        System.out.println("  * Precisa conter 1 letra minúscula");
        System.out.println("  * Precisa conter 1 número");
        System.out.println("  * Precisa conter 1 caractere especial");

        System.out.print(" Senha: ");
        String senha = getLeitor().nextLine();

        System.out.println("--------------------------------------------------------------------------------\n");

        LocalDate dataNascimento;

        dataNascimento = pegarDataNascimento();

        System.out.print(" CPF: ");
        String cpf = getLeitor().nextLine();

        System.out.println();

        return new UsuarioCadastrarRequest(nome, email, senha, dataNascimento, cpf);
    }

    private LocalDate pegarDataNascimento() {
        System.out.printf(" Data Nascimento (%s): ", FORMATO_DISPLAY);
        String dataStr = getLeitor().nextLine();


        try {
            return LocalDate.parse(dataStr, FORMATADOR_DATA);
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Formato de data inválido. Use o formato " + FORMATO_DISPLAY);
        }
    }

}