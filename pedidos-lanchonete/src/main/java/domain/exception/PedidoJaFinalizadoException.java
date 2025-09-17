package main.java.domain.exception;

public class PedidoJaFinalizadoException extends RuntimeException {
    public PedidoJaFinalizadoException() {
        super("Não é possível alterar um pedido finalizado.");
    }
}
