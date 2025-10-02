package com.aeso.source.view.menu.administrador.recrutador;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.usuario.UsuarioAtualizarRequest;
import com.aeso.source.dto.usuario.UsuarioResponse;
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

public class MenuEditarRecrutador extends Menu {

    private final UsuarioController usuarioController;
    private final UsuarioResponse recrutadorOriginal;
    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MenuEditarRecrutador(Leitor leitor, SessaoUsuario sessaoUsuario, UsuarioController usuarioController, UsuarioResponse recrutadorOriginal) {
        super(leitor);
        this.usuarioController = usuarioController;
        this.recrutadorOriginal = recrutadorOriginal;
    }

    @Override
    public void executarMenu() {

        var request = chamarMenu();

        if (request == null) {
            System.out.println("\n| Edição cancelada.");
            return;
        }
        usuarioController.atualizarUsuario(request);
        System.out.println("\n| Recrutador atualizado com sucesso!");

    }

    private UsuarioAtualizarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                            EDITAR RECRUTADOR");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Pressione ENTER para manter o valor atual. Digite '0' para cancelar.");

        // --- NOME ---
        System.out.println("\nNome atual: " + recrutadorOriginal.nome());
        System.out.print("Novo nome: ");

        String novoNomeStr = getLeitor().nextLine();
        if (novoNomeStr.equals("0")) return null;
        String novoNome = novoNomeStr.isBlank() ? recrutadorOriginal.nome() : novoNomeStr;

        // --- EMAIL ---
        System.out.println("\nEmail atual: " + recrutadorOriginal.email());
        System.out.print("Novo email: ");

        String novoEmailStr = getLeitor().nextLine();
        String novoEmail = novoEmailStr.isBlank() ? recrutadorOriginal.email() : novoEmailStr;

        // --- CPF ---
        System.out.println("\nCPF atual: " + recrutadorOriginal.cpf());
        System.out.print("Novo CPF (apenas números): ");

        String novoCpfStr = getLeitor().nextLine();
        String novoCpf = novoCpfStr.isBlank() ? recrutadorOriginal.cpf() : novoCpfStr;

        // --- DATA NASCIMENTO ---
        System.out.println("\nData de Nascimento atual: " + recrutadorOriginal.dataNascimento().format(FORMATADOR_DATA));
        System.out.print("Nova Data de Nascimento (dd/mm/aaaa): ");
        String novaDataStr = getLeitor().nextLine();
        LocalDate novaDataNascimento = novaDataStr.isBlank() ? recrutadorOriginal.dataNascimento() : LocalDate.parse(novaDataStr, FORMATADOR_DATA);

        return new UsuarioAtualizarRequest(
                recrutadorOriginal.id(),
                novoNome,
                novoEmail,
                novoCpf,
                TipoUsuario.RECRUTADOR,
                novaDataNascimento
        );
    }
}