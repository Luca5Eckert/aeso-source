package com.aeso.source.service.usuario.port;

public interface PasswordEncoder {
    String criptografar(String senha);

    boolean comparar(String senha1, String senha2);
}
