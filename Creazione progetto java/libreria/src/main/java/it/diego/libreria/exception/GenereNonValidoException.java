package it.diego.libreria.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class GenereNonValidoException extends RuntimeException {

    public GenereNonValidoException(String message) {
        super(message);
    }
}