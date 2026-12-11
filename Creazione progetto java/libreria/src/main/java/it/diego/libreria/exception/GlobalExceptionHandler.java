
package it.diego.libreria.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import it.diego.libreria.dto.ErroreResponseDTO;

// Gestisce globalmente le eccezioni dell'applicazione.
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Gestisce le eccezioni relative alle risorse non trovate.
    @ExceptionHandler({
            LibroNonTrovatoException.class,
            GenereNonTrovatoException.class,
            AutoreNonTrovatoException.class,
            CopiaNonTrovataException.class
    })
    public ResponseEntity<ErroreResponseDTO> gestisciNonTrovato(
            RuntimeException exception,
            HttpServletRequest request) {

        return creaRisposta(
                HttpStatus.NOT_FOUND,
                exception.getMessage(),
                request);
    }

    // Gestisce le eccezioni relative ai generi non validi.
    @ExceptionHandler(GenereNonValidoException.class)
    public ResponseEntity<ErroreResponseDTO> gestisciGenereNonValido(
            GenereNonValidoException exception,
            HttpServletRequest request) {

        return creaRisposta(
                HttpStatus.BAD_REQUEST,
                exception.getMessage(),
                request);
    }

    // Gestisce le eccezioni relative alle risorse ancora utilizzate.
    @ExceptionHandler({
            GenereInUsoException.class,
            AutoreInUsoException.class,
            LibroConCopieException.class
    })
    public ResponseEntity<ErroreResponseDTO> gestisciRisorsaInUso(
            RuntimeException exception,
            HttpServletRequest request) {

        return creaRisposta(
                HttpStatus.CONFLICT,
                exception.getMessage(),
                request);
    }

    // Gestisce gli errori di validazione dei DTO.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroreResponseDTO> gestisciErroriValidazione(
            MethodArgumentNotValidException exception,
            HttpServletRequest request) {

        String messaggio = exception.getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .filter(message -> message != null && !message.isBlank())
                .distinct()
                .collect(Collectors.joining("; "));

        if (messaggio.isEmpty()) {
            messaggio = "Dati della richiesta non validi";
        }

        return creaRisposta(
                HttpStatus.BAD_REQUEST,
                messaggio,
                request);
    }

    // Gestisce le ResponseStatusException.
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErroreResponseDTO> gestisciResponseStatus(
            ResponseStatusException exception,
            HttpServletRequest request) {

        HttpStatus status = HttpStatus.resolve(
                exception.getStatusCode().value());

        if (status == null) {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
        }

        return creaRisposta(
                status,
                exception.getReason(),
                request);
    }

    // Gestisce gli errori non previsti.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroreResponseDTO> gestisciErroreGenerico(
            Exception exception,
            HttpServletRequest request) {

        return creaRisposta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Si è verificato un errore interno del server",
                request);
    }

    // Crea la risposta JSON con i dettagli dell'errore.
    private ResponseEntity<ErroreResponseDTO> creaRisposta(
            HttpStatus status,
            String message,
            HttpServletRequest request) {

        ErroreResponseDTO errore = new ErroreResponseDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequestURI());

        return ResponseEntity.status(status).body(errore);
    }
}
