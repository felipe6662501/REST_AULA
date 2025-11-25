package com.example.rest_aula.util;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST) //
public class ProdutoDuplicadoException extends RuntimeException {

    public ProdutoDuplicadoException(String message) {
        super(message);
    }
}
