package main.java.infrastructure.repository;

import main.java.domain.entity.Tarefa;
import main.java.domain.repository.TarefaRepository;

import java.util.ArrayList;
import java.util.List;

public class TarefaRepositoryEmMemoria implements TarefaRepository {

    private final List<Tarefa> tarefas = new ArrayList<>();

    @Override
    public void salvar(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    @Override
    public List<Tarefa> listarTodos() {
        return new ArrayList<>(tarefas);
    }
}
