package main.java.application.usecase;

import main.java.domain.entity.Tarefa;
import main.java.domain.enums.StatusTarefa;
import main.java.domain.repository.TarefaRepository;

import java.util.List;
import java.util.stream.Collectors;

public class ListarTarefasPendentesUseCase {

    private  final TarefaRepository tarefaRepository;

    public ListarTarefasPendentesUseCase(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public List<Tarefa> executar() {
        return tarefaRepository.listarTodos().stream()
                .filter(t -> t.getStatus() == StatusTarefa.PENDENTE)
                .collect(Collectors.toList());
    }
}
