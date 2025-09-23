package com.aeso.source.infrastructure.util;

import com.aeso.source.service.usuario.port.PasswordEncoder;
import org.mindrot.jbcrypt.BCrypt;

public class PasswordEncoderAdapter implements PasswordEncoder {

    @Override
    public String criptografar(String senha) {
        return BCrypt.hashpw(senha, BCrypt.gensalt(12));
    }

    @Override
    public boolean comparar(String senhaPura, String senhaHash) {
        return BCrypt.checkpw(senhaPura, senhaHash);
    }
}
