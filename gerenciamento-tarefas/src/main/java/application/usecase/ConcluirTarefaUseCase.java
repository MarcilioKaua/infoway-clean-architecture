package main.java.application.usecase;

import main.java.domain.entity.Tarefa;
import main.java.domain.repository.TarefaRepository;

import java.util.List;

public class ConcluirTarefaUseCase {

    private final TarefaRepository tarefaRepository;

    public ConcluirTarefaUseCase(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public void executar(String descricao) {
        List<Tarefa> tarefas = tarefaRepository.listarTodos();
        Tarefa tarefa = tarefas.stream()
                .filter(t -> t.getDescricao().equalsIgnoreCase(descricao))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tarefa Não realizada"));

        tarefa.concluir();
    }
}
