package ru.liga.petclinic.advice;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import ru.liga.petclinic.dto.ApiError;
import ru.liga.petclinic.exception.PatientNotFoundException;

import java.util.List;

@ControllerAdvice
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(value = {PatientNotFoundException.class})
    protected ResponseEntity<Object> handleNotFoundException(RuntimeException ex, WebRequest request) {
        return handleExceptionInternal(ex,
                ApiError.builder().status(HttpStatus.NOT_FOUND).errors(List.of(ex.getMessage())).build(),
                new HttpHeaders(),
                HttpStatus.NOT_FOUND,
                request);
    }
}