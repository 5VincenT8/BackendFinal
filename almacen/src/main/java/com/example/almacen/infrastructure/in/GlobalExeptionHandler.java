package com.example.almacen.infrastructure.in;


import com.example.almacen.domain.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExeptionHandler {


    @ExceptionHandler(DuplicateLoteException.class)
    public ProblemDetail handleDuplicateLote(DuplicateLoteException ex) {
        // CONFLICT (409) es el código ideal para registros duplicados
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());

        problem.setTitle("Lote duplicado");
        problem.setProperty("timestamp", Instant.now());

        return problem;
    }

    @ExceptionHandler(LoteProductNotFoundException.class)
    public ProblemDetail handleLoteProductNotFound(LoteProductNotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());

        problem.setTitle("Lote no encontrado");
        problem.setProperty("timestamp", Instant.now());

        return problem;
    }

    @ExceptionHandler(StockInsuficienteException.class)
    public ProblemDetail handleStockInsuficiente(StockInsuficienteException ex) {
        // Usamos CONFLICT porque la acción entra en conflicto con el stock disponible
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());

        problem.setTitle("Stock insuficiente");
        problem.setProperty("timestamp", Instant.now());

        return problem;
    }


    @ExceptionHandler(VentaFailException.class)
    public ProblemDetail handleVentaFail(VentaFailException ex) {
        // Usamos BAD_REQUEST (400) porque es un fallo de lógica de negocio
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());

        problem.setTitle("Error en la venta");
        problem.setProperty("timestamp", Instant.now());

        return problem;
    }

    @ExceptionHandler(VentaNotFoundException.class)
    public ProblemDetail handleVentaNotFound(VentaNotFoundException ex) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Venta no encontrada");
        problem.setProperty("timestamp", Instant.now());

        return problem;
    }
    @ExceptionHandler(DuplicateCategoryException.class)
    public ResponseEntity<Object> handleDuplicateCategory(DuplicateCategoryException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("message", ex.getMessage());
        body.put("status", HttpStatus.CONFLICT.value());

        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<Object> handleResourceNotFound(CategoryNotFoundException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("message", ex.getMessage());
        body.put("status", HttpStatus.NOT_FOUND.value());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(DuplicateProductException.class)
    public ProblemDetail handleDuplicateProduct(DuplicateProductException ex){
        ProblemDetail problem= ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        problem.setTitle("Producto Duplicado");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ProblemDetail handleProductNotFound(ProductNotFoundException ex) {

        ProblemDetail problem =
                ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Producto no encontrado");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }
}
