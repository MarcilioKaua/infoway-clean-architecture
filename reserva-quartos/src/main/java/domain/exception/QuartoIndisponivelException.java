package main.java.domain.exception;

public class QuartoIndisponivelException extends RuntimeException {
    public QuartoIndisponivelException(int numero) {
        super("Quarto " + numero + " não está disponível para reserva.");
    }
}
