package com.aeso.source.dto.tag;

public record TagResponse(String value) {

    @Override
    public String toString() {
        return value;
    }
}
