package main.java.domain.entity;

import main.java.domain.enums.StatusTarefa;

public class Tarefa {
    private final String descricao;
    private StatusTarefa status;


    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.status = StatusTarefa.PENDENTE;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void concluir() {
        if (status == StatusTarefa.CONCLUIDA) {
            throw new IllegalStateException("Tarefa já está concluída");
        }
        this.status = StatusTarefa.CONCLUIDA;
    }
}
