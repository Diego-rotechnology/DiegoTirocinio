package it.diego.libreria.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Eccezione utilizzata quando un genere non viene trovato.
@ResponseStatus(HttpStatus.NOT_FOUND)
public class GenereNonTrovatoException extends RuntimeException {

    public GenereNonTrovatoException(String message) {
        super(message);
    }
}