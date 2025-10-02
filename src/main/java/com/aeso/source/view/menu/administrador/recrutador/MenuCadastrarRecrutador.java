package com.aeso.source.view.menu.administrador.recrutador;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.usuario.UsuarioAdicionarRequest;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.model.usuario.valueobject.Cpf;
import com.aeso.source.model.usuario.valueobject.Email;
import com.aeso.source.model.usuario.valueobject.Nome;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class MenuCadastrarRecrutador extends Menu {

    private final UsuarioController usuarioController;
    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MenuCadastrarRecrutador(Leitor leitor, SessaoUsuario sessaoUsuario, UsuarioController usuarioController) {
        super(leitor);
        this.usuarioController = usuarioController;
    }

    @Override
    public void executarMenu() {
        var request = chamarMenu();

        if (request == null) {
            System.out.println("\n| Operação cancelada.");
            return;
        }

        usuarioController.adicionar(request);
        System.out.println("\n| Recrutador cadastrado com sucesso!");
    }

    private UsuarioAdicionarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                        CADASTRAR NOVO RECRUTADOR");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Digite '0' a qualquer momento para cancelar a operação.");

        System.out.print("\nNome completo: ");
        String nomeStr = getLeitor().nextLine();
        if (nomeStr.equals("0")) return null;

        System.out.print("Email: ");
        String emailStr = getLeitor().nextLine();

        System.out.print("CPF (apenas números): ");
        String cpfStr = getLeitor().nextLine();

        System.out.print("Senha: ");
        String senha = getLeitor().nextLine();

        System.out.print("Data de Nascimento (dd/mm/aaaa): ");
        String dataStr = getLeitor().nextLine();
        LocalDate dataNascimento = LocalDate.parse(dataStr, FORMATADOR_DATA);

        return new UsuarioAdicionarRequest(
                nomeStr, emailStr, senha
                , TipoUsuario.RECRUTADOR,
                dataNascimento, cpfStr );
    }

}