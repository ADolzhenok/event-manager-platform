package dev.sorokin.eventmanager.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler({MethodArgumentNotValidException.class, ConstraintViolationException.class})
    ResponseEntity<ErrorMessageResponse> handleValidationException(Exception ex){
        List<String> exceptions = List.of();
        if (ex instanceof MethodArgumentNotValidException validEx) {
            exceptions = validEx.getBindingResult()
                    .getFieldErrors().stream()
                    .map(error -> error.getField() + ": " + error.getDefaultMessage())
                    .toList();
        }

        return ResponseEntity
                .status(400)
                .body(ErrorMessageResponse.builder()
                        .message("Validation error")
                        .detailedMessage(exceptions.isEmpty() ? ex.getMessage() : exceptions.toString())
                        .build());
    }

    @ExceptionHandler(NoSuchElementException.class)
    ResponseEntity<ErrorMessageResponse> handleNoExistingElement(NoSuchElementException ex){
        return ResponseEntity
                .status(404)
                .body(ErrorMessageResponse.builder()
                        .message("Element doesn't exist")
                        .detailedMessage(ex.getMessage())
                        .build());
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ErrorMessageResponse> handleException(Exception ex){
        return ResponseEntity.status(500)
                .body(ErrorMessageResponse.builder()
                        .message("Error")
                        .detailedMessage(ex.getMessage())
                        .build());
    }

}
