package it.diego.libreria.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class AutoreInUsoException extends RuntimeException {

    public AutoreInUsoException(String message) {
        super(message);
    }
}