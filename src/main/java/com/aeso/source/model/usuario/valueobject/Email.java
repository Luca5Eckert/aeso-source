package com.aeso.source.model.usuario.valueobject;

import com.aeso.source.model.usuario.exception.EmailException;
import org.apache.commons.validator.routines.EmailValidator;

public record Email(String address) {

    public Email(String address){
        if(address == null || address.isBlank()){
            throw new EmailException("Email não pode ser branco");
        }
        if(address.length() > 150){
            throw new EmailException("Email não pode ser maior que 150 caracteres");
        }
        if(!eValido(address)){
            throw new EmailException("Email não é valido !!");
        }
            
        this.address = address;
    }

    private boolean eValido(String address) {
        return EmailValidator.getInstance().isValid(address);
    }

}
