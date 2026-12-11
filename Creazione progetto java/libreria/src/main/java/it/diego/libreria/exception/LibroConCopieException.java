package it.diego.libreria.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class LibroConCopieException extends RuntimeException {

    public LibroConCopieException(String message) {
        super(message);
    }
}