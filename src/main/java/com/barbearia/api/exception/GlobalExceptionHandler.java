package com.barbearia.api.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<Map<String, String>> regra(RegraNegocioException e) { return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage())); }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validacao(MethodArgumentNotValidException e) { return ResponseEntity.badRequest().body(Map.of("erro", "Dados inválidos", "detalhe", e.getBindingResult().getFieldError().getDefaultMessage())); }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> geral(Exception e) { return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("erro", "Erro interno", "detalhe", e.getMessage())); }
}
