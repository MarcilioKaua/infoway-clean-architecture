package main.java.domain.entity;

import main.java.domain.enums.Status;
import main.java.domain.exception.QuartoIndisponivelException;

public class Quarto {
    private int numero;
    private String tipo;
    private Status status;

    public Quarto(int numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
        this.status = Status.DISPONIVEL;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public Status getStatus() {
        return status;
    }

    public void reservar() {
        if (status == Status.OCUPADO) {
            throw new QuartoIndisponivelException(numero);
        }
        this.status = Status.OCUPADO;
    }

    public void liberar() {
        this.status = Status.DISPONIVEL;
    }
}
