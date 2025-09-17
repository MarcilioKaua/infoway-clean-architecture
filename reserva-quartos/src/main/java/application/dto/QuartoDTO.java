package main.java.application.dto;

import main.java.domain.enums.Status;

public class QuartoDTO {
    private int numero;
    private String tipo;
    private Status status;

    public QuartoDTO(int numero, String tipo, Status status) {
        this.numero = numero;
        this.tipo = tipo;
        this.status = status;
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

    @Override
    public String toString() {
        return "Quarto " + numero + " (" + tipo + ") - " + status;
    }
}