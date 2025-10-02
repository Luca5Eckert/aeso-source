package com.aeso.source.view.menu.administrador.recrutador;

import com.aeso.source.controller.UsuarioController;
import com.aeso.source.dto.usuario.UsuarioResponse;
import com.aeso.source.infrastructure.util.ConsoleUtil;
import com.aeso.source.view.Leitor;
import com.aeso.source.view.SessaoUsuario;
import com.aeso.source.view.menu.Menu;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;

public class MenuListarRecrutadores extends Menu {

    private final SessaoUsuario sessaoUsuario;
    private final UsuarioController usuarioController;
    private List<UsuarioResponse> recrutadoresCache;

    public MenuListarRecrutadores(Leitor leitor, SessaoUsuario sessaoUsuario, UsuarioController usuarioController) {
        super(leitor);
        this.sessaoUsuario = sessaoUsuario;
        this.usuarioController = usuarioController;
    }

    @Override
    public void executarMenu() {
        if (recrutadoresCache == null) {
            recrutadoresCache = usuarioController.pegarUsuarios();
        }

        String entrada = chamarMenu(recrutadoresCache);

        if (verificarSeUsuarioEscolheuRecrutador(entrada, recrutadoresCache)) {
            return;
        }

        switch (entrada.trim().toUpperCase()) {
            case "0" -> setProximoMenu(new MenuGerenciarRecrutador(getLeitor(), sessaoUsuario));
            case "R" -> recarregarRecrutadores();
            default -> setProximoMenu(this);
        }
    }

    private void recarregarRecrutadores() {
        this.recrutadoresCache = usuarioController.pegarUsuarios();
        setProximoMenu(this);
    }

    private String chamarMenu(List<UsuarioResponse> recrutadores) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                          LISTA DE RECRUTADORES");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" 0 - Voltar");
        System.out.println(" R - Recarregar");
        System.out.println("\n Digite o número do recrutador para ver mais detalhes:");
        System.out.println("--------------------------------------------------------------------------------");

        ConsoleUtil.imprimirLista(recrutadores);

        System.out.println("--------------------------------------------------------------------------------");
        return getLeitor().nextLine();
    }

    private boolean verificarSeUsuarioEscolheuRecrutador(String entrada, List<UsuarioResponse> recrutadores) {
        if (!NumberUtils.isCreatable(entrada)) return false;

        int index = Integer.parseInt(entrada) - 1;

        if (index >= 0 && index < recrutadores.size()) {
            var recrutadorResponse = recrutadores.get(index);

            setProximoMenu(new MenuVisualizarRecrutador(getLeitor(), sessaoUsuario, usuarioController, recrutadorResponse, this));
            return true;
        }
        return false;
    }
}