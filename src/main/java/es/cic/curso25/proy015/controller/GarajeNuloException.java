package es.cic.curso25.proy015.controller;

public class GarajeNuloException extends RuntimeException{

    public GarajeNuloException() {

    }
    
    public GarajeNuloException(String message) {
        super(message);
    }

    public GarajeNuloException(String message, Throwable throwable) {
        super(message, throwable);
    }
}
