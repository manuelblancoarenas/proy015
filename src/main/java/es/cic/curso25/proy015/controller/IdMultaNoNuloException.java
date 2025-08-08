package es.cic.curso25.proy015.controller;

public class IdMultaNoNuloException extends RuntimeException {

    public IdMultaNoNuloException() {

    }
    
    public IdMultaNoNuloException(String message) {
        super(message);
    }

    public IdMultaNoNuloException(String message, Throwable throwable) {
        super(message, throwable);
    }
}
