package com.aeso.source.view.menu.administrador.usuario;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.usuario.UsuarioAdicionarRequest;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class MenuCadastrarUsuario extends Menu {

    private final UsuarioController usuarioController;
    private final SessaoUsuario sessaoUsuario;

    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MenuCadastrarUsuario(Leitor leitor, SessaoUsuario sessaoUsuario, UsuarioController usuarioController) {
        super(leitor);
        this.usuarioController = usuarioController;
        this.sessaoUsuario = sessaoUsuario;
    }

    @Override
    public void executarMenu() {
        var request = chamarMenu();

        if (request == null) {
            System.out.println("\n| Operação cancelada.");
            setProximoMenu(new MenuGerenciarUsuarios(getLeitor(), sessaoUsuario));
            return;
        }

        usuarioController.adicionar(request);
        System.out.println("\n| Recrutador cadastrado com sucesso!");

        setProximoMenu(new MenuGerenciarUsuarios(getLeitor(), sessaoUsuario));
    }

    private UsuarioAdicionarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                        CADASTRAR NOVO USUÁRIO");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite '0' a qualquer momento para cancelar a operação.");

        System.out.print("\n Nome completo: ");
        String nomeStr = getLeitor().nextLine();
        if (nomeStr.equals("0")) return null;

        System.out.print(" Email: ");
        String emailStr = getLeitor().nextLine();

        System.out.print(" CPF (apenas números): ");
        String cpfStr = getLeitor().nextLine();

        System.out.print(" Senha: ");
        String senha = getLeitor().nextLine();

        System.out.print(" Data de Nascimento (dd/mm/aaaa): ");
        var dataNascimento = pegarDataNascimento();

        var tipos = TipoUsuario.pegarTodos();
        System.out.println(" Escolha Tipo Usuário: ");
        ConsoleUtil.imprimirLista(tipos);

        int escolha = getLeitor().nextInt();
        TipoUsuario tipoUsuario = TipoUsuario.pegar(escolha-1);

        return new UsuarioAdicionarRequest(
                nomeStr, emailStr, senha
                , tipoUsuario
                , dataNascimento, cpfStr );
    }

    private LocalDate pegarDataNascimento() {
        String dataStr = getLeitor().nextLine();

        try {
            return LocalDate.parse(dataStr, FORMATADOR_DATA);

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Formato de data inválido. Use o formato (dd/mm/aaaa)");
        }
    }

}