package com.aeso.source.model.curriculo.enumerator;

public enum Escolaridade {
    SEM_ESCOLARIDADE("Sem escolaridade"),
    ENSINO_FUNDAMENTAL_INCOMPLETO("Ensino fundamental incompleto"),
    ENSINO_FUNDAMENTAL_COMPLETO("Ensino fundamental completo"),
    ENSINO_MEDIO_INCOMPLETO("Ensino médio incompleto"),
    ENSINO_MEDIO_COMPLETO("Ensino médio completo"),
    ENSINO_SUPERIOR_INCOMPLETO("Ensino superior incompleto"),
    ENSINO_SUPERIOR_COMPLETO("Ensino superior completo"),
    POS_GRADUACAO("Pós-graduação"),
    MESTRADO("Mestrado"),
    DOUTORADO("Doutorado");

    private final String descricao;

    Escolaridade(String descricao) {
        this.descricao = descricao;
    }

    Escolaridade(){
        this.descricao= "";
    }

    public String getDescricao() {
        return descricao;
    }

    // public Escolaridade pegarEscolidadasAEDasd(int opcao){opcao--;}

    @Override
    public String toString() {
        return descricao;
    }
}