package main.java.application.usecase;

import main.java.domain.entity.Tarefa;
import main.java.domain.repository.TarefaRepository;

public class CriarTarefaUseCase {

    private final TarefaRepository tarefaRepository;

    public CriarTarefaUseCase(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public void executar(String descricao) {
        Tarefa tarefa = new Tarefa(descricao);
        tarefaRepository.salvar(tarefa);
    }
}
