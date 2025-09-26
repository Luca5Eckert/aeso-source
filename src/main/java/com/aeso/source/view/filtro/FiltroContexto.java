package com.aeso.source.view.filtro;

import com.aeso.source.controller.TagController;

public class FiltroContexto {
    private final TagController tagController;

    public FiltroContexto(TagController tagController) {
        this.tagController = tagController;
    }

    public TagController getTagController() {
        return tagController;
    }
}