package com.aeso.source.model.usuario.valueobject;

import com.aeso.source.model.usuario.exception.CpfException;
import br.com.caelum.stella.format.CPFFormatter;
import br.com.caelum.stella.format.Formatter;
import br.com.caelum.stella.validation.CPFValidator;
import br.com.caelum.stella.validation.InvalidStateException;

public record Cpf(String value) {

    public Cpf(String value) {
        if (value == null || value.isBlank()) {
            throw new CpfException("CPF não pode ser nulo ou em branco.");
        }

        String unformattedValue = value.replaceAll("[^0-9]", "");

        if (unformattedValue.length() != 11) {
            throw new CpfException("O CPF deve conter exatamente 11 dígitos.");
        }

        if (!isValid(unformattedValue)) {
            throw new CpfException("O número do CPF fornecido não é válido.");
        }

        this.value = format(unformattedValue);
    }

    public String getUnformattedValue() {
        return this.value.replaceAll("[^0-9]", "");
    }

    private static String format(String cpf) {
        Formatter formatter = new CPFFormatter();
        return formatter.format(cpf);
    }

    private static boolean isValid(String cpf) {
        CPFValidator validator = new CPFValidator();
        try {
            validator.assertValid(cpf);
            return true;
        } catch (InvalidStateException e) {
            return false;
        }
    }

}