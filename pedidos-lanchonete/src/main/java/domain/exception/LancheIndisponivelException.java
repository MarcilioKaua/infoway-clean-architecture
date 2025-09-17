package main.java.domain.exception;

public class LancheIndisponivelException extends RuntimeException {
    public LancheIndisponivelException(String nome) {
        super("Lanche indisponível: " + nome);
    }
}
