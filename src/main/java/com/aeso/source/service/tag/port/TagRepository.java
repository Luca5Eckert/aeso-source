package com.aeso.source.service.tag.port;

import com.aeso.source.model.tag.Tag;

import java.util.Optional;

public interface TagRepository {
    void adicionar(Tag tag);

    Optional<Tag> buscarPeloValor(String valor);
}
