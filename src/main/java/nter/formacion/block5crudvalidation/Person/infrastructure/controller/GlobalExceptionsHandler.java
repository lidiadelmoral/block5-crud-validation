package nter.formacion.block5crudvalidation.Person.infrastructure.controller;

import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.output.CustomError;
import nter.formacion.block5crudvalidation.shared.exception.EntityNotFoundException;
import nter.formacion.block5crudvalidation.shared.exception.UnprocessableEntityException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionsHandler {
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<CustomError> notFound(EntityNotFoundException ex){
        System.out.println("ENTRA");
        return new ResponseEntity<>(new CustomError(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), ex.getMessage()), HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.joining("; "));

        CustomError error = new CustomError(
                LocalDateTime.now(),
                HttpStatus.UNPROCESSABLE_CONTENT.value(),
                message
        );
        return new ResponseEntity<>(error, HttpStatus.UNPROCESSABLE_CONTENT);
    }
    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<CustomError> unprocessableEntity(UnprocessableEntityException ex) {
        return new ResponseEntity<>(
                new CustomError(
                        LocalDateTime.now(),
                        HttpStatus.UNPROCESSABLE_CONTENT.value(),
                        ex.getMessage()),
                HttpStatus.UNPROCESSABLE_CONTENT);
    }
}
