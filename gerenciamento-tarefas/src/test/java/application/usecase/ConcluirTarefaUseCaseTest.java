package test.java.application.usecase;

import main.java.application.usecase.ConcluirTarefaUseCase;
import main.java.domain.entity.Tarefa;
import main.java.domain.enums.StatusTarefa;
import main.java.domain.repository.TarefaRepository;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;

public class ConcluirTarefaUseCaseTest {
    static class FakeTarefaRepository implements TarefaRepository {

        private final List<Tarefa> tarefas = new ArrayList<>();

        @Override
        public void salvar(Tarefa tarefa) {
            tarefas.add(tarefa);
        }

        @Override
        public List<Tarefa> listarTodos() {
            return tarefas;
        }
    }

    @Test
    public void deveConcluirTarefaExistente() {
        FakeTarefaRepository fakeTarefaRepository = new FakeTarefaRepository();
        Tarefa tarefa = new Tarefa("Fazer exercícios");
        fakeTarefaRepository.salvar(tarefa);

        ConcluirTarefaUseCase concluirTarefaUseCase = new ConcluirTarefaUseCase(fakeTarefaRepository);
        concluirTarefaUseCase.executar("Fazer exercícios");

        assertEquals(StatusTarefa.CONCLUIDA, tarefa.getStatus());
    }

    @Test
    public void deveLancarExcecaoSeTarefaNaoExistir() {
        FakeTarefaRepository fakeTarefaRepository = new FakeTarefaRepository();
        ConcluirTarefaUseCase concluirTarefaUseCase = new ConcluirTarefaUseCase(fakeTarefaRepository);

        assertThrows(IllegalArgumentException.class, () -> concluirTarefaUseCase.executar("Inexistente"));
    }
}
