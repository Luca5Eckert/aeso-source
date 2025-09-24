package com.aeso.source.service.tag.port;

import com.aeso.source.model.tag.Tag;

import java.util.List;
import java.util.Optional;

public interface TagRepository {

    void adicionar(Tag tag);

    Optional<Tag> buscarPeloValor(String valor);

    List<Tag> buscarTags();

    List<Tag> buscarTagsAssociadasPorUsuario(long idUsuario);

}
