package com.aeso.source.service.tag.mapper;

import com.aeso.source.dto.tag.TagAdicionarRequest;
import com.aeso.source.dto.tag.TagResponse;
import com.aeso.source.model.tag.Tag;

public class TagMapper {

    public Tag toEntity(TagAdicionarRequest tagAdicionarRequest){
        return new Tag(tagAdicionarRequest.value());
    }

    public TagResponse toResponse(Tag tag) {
        return new TagResponse(tag.getValor());
    }

}
