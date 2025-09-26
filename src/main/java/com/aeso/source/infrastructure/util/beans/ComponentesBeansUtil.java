package com.aeso.source.infrastructure.util.beans;

import com.aeso.source.infrastructure.util.PasswordEncoderAdapter;
import com.aeso.source.service.usuario.port.PasswordEncoder;

public class ComponentesBeansUtil {

    private final static PasswordEncoder PASSWORD_ENCODER = new PasswordEncoderAdapter();


    public static PasswordEncoder pegarPasswordEncoder(){
        return PASSWORD_ENCODER;
    }

}
