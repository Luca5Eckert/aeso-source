package com.aeso.source.view.filtro;

// No seu enum: com.aeso.source.service.filtro.enumerator.TipoFiltro
import com.aeso.source.model.vaga.enumerator.ModeloDeTrabalho;
import com.aeso.source.model.vaga.enumerator.TipoVaga;

import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public enum TipoFiltro {
    MODELO_DE_TRABALHO("modelo_trabalho") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return ModeloDeTrabalho.pegarLista();
        }
    },

    TIPO_VAGA("tipo_vaga") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return TipoVaga.pegarLista();
        }
    },
    TAGS("tag") {
        @Override
        public List<?> obterOpcoes(FiltroContexto contexto) {
            return contexto.getTagController().buscarTags();
        }
    };

    private final String bancoDados;

    TipoFiltro(String bancoDados) {
        this.bancoDados = bancoDados;
    }

    public String getBancoDados() {
        return bancoDados;
    }

    public abstract List<?> obterOpcoes(FiltroContexto contexto);

    public static TipoFiltro pegarTipoVaga(int num) {
        return values()[num];
    }

    public static List<TipoFiltro> pegarListaVagas() {
        return Arrays.asList(values());
    }
}
