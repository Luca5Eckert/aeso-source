package com.aeso.source.model.empresa.valueobject;

import com.aeso.source.model.empresa.exception.NomeException;

public record Nome (String value) {

    public Nome(String value){
        if(value.isBlank()){
            throw new NomeException("Nome não pode ser branco");
        }
        if(value.length() >= 100){
            throw new NomeException("O nome não pode ser maior que 100 caracteres");
        }
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }
}
