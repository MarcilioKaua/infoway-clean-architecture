package main.java.domain.repository;

import main.java.domain.entity.Tarefa;

import java.util.List;

public interface TarefaRepository {
    void salvar(Tarefa tarefa);
    List<Tarefa> listarTodos();
}
