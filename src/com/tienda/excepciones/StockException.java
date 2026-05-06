package com.tienda.excepciones;

public class StockException extends Exception {
    public StockException(String mensaje) {
        super(mensaje);
    }
}