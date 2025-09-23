package com.aeso.source.service.autenticacao.validador;

import com.aeso.source.model.usuario.exception.PasswordValidationException;

import java.util.Objects;

public class PasswordValidator {

    private static final int MIN_LENGTH = 8;
    private static final int MAX_LENGTH = 64;

    public static void validar(String password) {
        if (Objects.isNull(password)) {
            throw new PasswordValidationException("A senha não pode ser nula.");
        }

        if (password.length() < MIN_LENGTH) {
            throw new PasswordValidationException(
                    "A senha deve ter pelo menos " + MIN_LENGTH + " caracteres."
            );
        }

        if (password.length() > MAX_LENGTH) {
            throw new PasswordValidationException(
                    "A senha deve ter no máximo " + MAX_LENGTH + " caracteres."
            );
        }

        if (!password.chars().anyMatch(Character::isUpperCase)) {
            throw new PasswordValidationException(
                    "A senha deve conter pelo menos uma letra maiúscula."
            );
        }

        if (!password.chars().anyMatch(Character::isLowerCase)) {
            throw new PasswordValidationException(
                    "A senha deve conter pelo menos uma letra minúscula."
            );
        }

        if (!password.chars().anyMatch(Character::isDigit)) {
            throw new PasswordValidationException(
                    "A senha deve conter pelo menos um número."
            );
        }

        if (!temCaracterEspecial(password)) {
            throw new PasswordValidationException(
                    "A senha deve conter pelo menos um caractere especial."
            );
        }
    }

    private static boolean temCaracterEspecial(String password) {
        return !password.chars().anyMatch(c -> !Character.isLetterOrDigit(c) && !Character.isWhitespace(c));
    }


}