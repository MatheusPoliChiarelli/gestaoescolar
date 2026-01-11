package br.com.matheuspoli.gestaoescolar.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice 
public class GlobalExceptionHandler {

    // Captura erro de CPF/Email duplicado
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleDuplicateEntry(DataIntegrityViolationException e) {
        Map<String, String> erro = new HashMap<>();
        erro.put("erro", "Já existe um cadastro com este CPF ou Email.");
        erro.put("solucao", "Verifique os dados e tente novamente.");
        
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }
    
    // Captura erros gerais
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception e) {
        Map<String, String> erro = new HashMap<>();
        erro.put("erro", "Ocorreu um erro interno no servidor.");
        erro.put("detalhe", e.getMessage());
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}