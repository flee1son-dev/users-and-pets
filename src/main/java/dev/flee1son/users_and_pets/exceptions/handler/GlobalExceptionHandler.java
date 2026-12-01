package dev.flee1son.users_and_pets.exceptions.handler;

import dev.flee1son.users_and_pets.exceptions.dto.ServerMessageError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {
    private final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler
    public ResponseEntity<ServerMessageError> handleGenericException(
            Exception e
    ){
        log.error("Got a generic exception");

        var error = new ServerMessageError(
                "Server error",
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler
    public ResponseEntity<ServerMessageError> handleValidationErrorException(
            MethodArgumentNotValidException e
    ){
        log.error("Got a validation exception");
        var detailedMessage = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ":" + error.getDefaultMessage())
                .collect(Collectors.joining(","));

        var error = new ServerMessageError(
                "Validation error",
                detailedMessage,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler
    public ResponseEntity<ServerMessageError> handleNoSuchElementException(
            NoSuchElementException e
    ){
        log.error("Got a no such elements exception");

        var error = new ServerMessageError(
                "Not found",
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
