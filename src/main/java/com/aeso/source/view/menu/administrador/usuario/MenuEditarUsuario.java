package com.aeso.source.view.menu.administrador.usuario;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.usuario.UsuarioAtualizarRequest;
import com.aeso.source.dto.usuario.UsuarioResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.infrastructure.util.beans.UsuarioBeansUtil;
import com.aeso.source.model.usuario.enumerator.TipoUsuario;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import org.apache.commons.lang3.math.NumberUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MenuEditarUsuario extends Menu {

    private final UsuarioController usuarioController;
    private final UsuarioResponse usuarioOriginal;
    private final SessaoUsuario sessaoUsuario;

    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MenuEditarUsuario(Leitor leitor, SessaoUsuario sessaoUsuario, UsuarioController usuarioController, UsuarioResponse usuarioOriginal, Menu proximoMenu) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.usuarioController = usuarioController;
        this.usuarioOriginal = usuarioOriginal;
        setProximoMenu(proximoMenu);
    }

    @Override
    public void executarMenu() {

        var request = chamarMenu();

        if (request == null) {
            System.out.println("\n| Edição cancelada.");
            setProximoMenu(new MenuVisualizarUsuario(getLeitor(), sessaoUsuario, UsuarioBeansUtil.pegarInstanciaUsuarioController(), usuarioOriginal, devolverProximoMenu()));
            return;
        }

        usuarioController.atualizarUsuario(request);
        System.out.println("\n| Usuário atualizado com sucesso!");

       setProximoMenu(new MenuVisualizarUsuario(getLeitor(), sessaoUsuario, UsuarioBeansUtil.pegarInstanciaUsuarioController(), usuarioController.buscarUsuarioPorId(usuarioOriginal.id()), devolverProximoMenu()));

    }

    private UsuarioAtualizarRequest chamarMenu() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                            EDITAR USUÁRIO");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" Pressione ENTER para manter o valor atual. Digite '0' para cancelar.");

        // --- NOME ---
        System.out.println("\nNome atual: " + usuarioOriginal.nome());
        System.out.print("Novo nome: ");

        String novoNomeStr = getLeitor().nextLine();
        if (novoNomeStr.equals("0")) return null;
        String novoNome = novoNomeStr.isBlank() ? usuarioOriginal.nome() : novoNomeStr;

        // --- EMAIL ---
        System.out.println("\nEmail atual: " + usuarioOriginal.email());
        System.out.print("Novo email: ");

        String novoEmailStr = getLeitor().nextLine();
        String novoEmail = novoEmailStr.isBlank() ? usuarioOriginal.email() : novoEmailStr;

        // --- CPF ---
        System.out.println("\nCPF atual: " + usuarioOriginal.cpf());
        System.out.print("Novo CPF (apenas números): ");

        String novoCpfStr = getLeitor().nextLine();
        String novoCpf = novoCpfStr.isBlank() ? usuarioOriginal.cpf() : novoCpfStr;

        // --- DATA NASCIMENTO ---
        System.out.println("\nData de Nascimento atual: " + usuarioOriginal.dataNascimento().format(FORMATADOR_DATA));
        System.out.print("Nova Data de Nascimento (dd/mm/aaaa): ");
        String novaDataStr = getLeitor().nextLine();
        LocalDate novaDataNascimento = novaDataStr.isBlank() ? usuarioOriginal.dataNascimento() : LocalDate.parse(novaDataStr, FORMATADOR_DATA);

        // --- TIPO USUÁRIO ---
        var tipos = TipoUsuario.pegarTodos();
        System.out.println("\nTipo de Usuário atual: " + usuarioOriginal.tipo());
        System.out.println("Novo tipo de usuário: ");
        ConsoleUtil.imprimirLista(tipos);

        String escolha = getLeitor().nextLine();
        TipoUsuario tipoUsuario = escolha.isBlank() || eString(escolha) ? usuarioOriginal.tipo() : TipoUsuario.pegar(Integer.parseInt(escolha));


        return new UsuarioAtualizarRequest(
                usuarioOriginal.id(),
                novoNome,
                novoEmail,
                novoCpf,
                tipoUsuario,
                novaDataNascimento
        );
    }

    private boolean eString(String entrada) {
        return !NumberUtils.isCreatable(entrada);
    }
}