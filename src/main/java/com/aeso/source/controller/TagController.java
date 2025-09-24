package com.aeso.source.controller;

import com.aeso.source.dto.tag.TagAdicionarRequest;
import com.aeso.source.dto.tag.TagResponse;
import com.aeso.source.service.tag.TagService;
import com.aeso.source.service.tag.mapper.TagMapper;

public class TagController {

    private final TagService tagService;
    private final TagMapper tagMapper;

    public TagController(TagService tagService, TagMapper tagMapper) {
        this.tagService = tagService;
        this.tagMapper = tagMapper;
    }

    public void adicionar(TagAdicionarRequest tagAdicionarRequest){
        var tag = tagMapper.toEntity(tagAdicionarRequest);
        tagService.adicionar(tag);
    }

    public TagResponse buscarPeloValor(String valor){
        var tag = tagService.buscarPeloValor(valor);
        return tagMapper.toResponse(tag);
    }



}
