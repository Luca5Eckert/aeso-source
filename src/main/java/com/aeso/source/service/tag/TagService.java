package com.aeso.source.service.tag;

import com.aeso.source.model.tag.Tag;
import com.aeso.source.model.tag.exception.TagException;
import com.aeso.source.service.tag.port.TagRepository;

import java.util.List;

public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public void adicionar(Tag tag) {
        if(tag == null) throw new TagException("Tag não pode ser nula");

        tagRepository.adicionar(tag);
    }

    public Tag buscarPeloValor(String valor) {
        return tagRepository.buscarPeloValor(valor).orElseThrow(() -> new TagException("Tag não encontrada com valor: " + valor));
    }

    public List<Tag> buscarTags() {
        return tagRepository.buscarTags();
    }

    public List<Tag> buscarTagsAssociadasEmUsuario(long id) {
        return tagRepository.buscarTagsAssociadasPorUsuario(id);
    }

    public void deletarAssociacaoComUsuario(String tag, long idSessao) {
        tagRepository.buscarPeloValor(tag).orElseThrow(() -> new TagException("Tag não existe"));

        tagRepository.deletarAssociacaoComUsuario(tag, idSessao);
    }

    public void adicionarAssociacaoTagUsuario(String tag, long idSessao) {
        if(!tagRepository.existeRelacaoEntreTagEUsuario(tag, idSessao)) throw new TagException("Relação já existe");

        tagRepository.adicionarAssociacaoTagUsuario(tag, idSessao);

    }
}
