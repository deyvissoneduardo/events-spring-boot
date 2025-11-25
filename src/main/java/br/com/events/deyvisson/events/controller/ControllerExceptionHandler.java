package br.com.events.deyvisson.events.controller;

import br.com.events.deyvisson.events.dto.ErrorDTO;
import br.com.events.deyvisson.events.exception.NotFoundExeption;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(NotFoundExeption.class)
    public ResponseEntity<ErrorDTO> handleException(NotFoundExeption e) {
        return ResponseEntity.ok(new ErrorDTO(e.getMessage()));
    }
}
