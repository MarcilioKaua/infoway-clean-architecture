package main.java;

import main.java.application.usecase.ConcluirTarefaUseCase;
import main.java.application.usecase.CriarTarefaUseCase;
import main.java.application.usecase.ListarTarefasPendentesUseCase;
import main.java.domain.repository.TarefaRepository;
import main.java.infrastructure.repository.TarefaRepositoryEmMemoria;

public class Main {
    public static void main(String[] args) {
        TarefaRepository repo = new TarefaRepositoryEmMemoria();

        CriarTarefaUseCase criar = new CriarTarefaUseCase(repo);
        ListarTarefasPendentesUseCase listarPendentes = new ListarTarefasPendentesUseCase(repo);
        ConcluirTarefaUseCase concluir = new ConcluirTarefaUseCase(repo);

        criar.executar("Estudar Clean Code");
        criar.executar("Fazer Execícios");
        criar.executar("Arrumar a casa");

        System.out.println("Pendente:");
        listarPendentes.executar().forEach(t ->
                System.out.println(t.getDescricao() + " - " + t.getStatus()));

        concluir.executar("Estudar Clean Code");

        System.out.println("\nDepois de concluir uma tarefa: ");
        listarPendentes.executar().forEach(t ->
                System.out.println(t.getDescricao() + " - " + t.getStatus())
        );
    }
}