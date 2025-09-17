package test.java.application.usecase;

import main.java.application.usecase.CriarTarefaUseCase;
import main.java.domain.entity.Tarefa;
import main.java.domain.repository.TarefaRepository;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;

public class CriarTarefaUseCaseTest {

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
    public void deveCriarTarefaComDescricao() {
        FakeTarefaRepository fakeTarefaRepository = new FakeTarefaRepository();
        CriarTarefaUseCase CriarTarefaUseCase = new CriarTarefaUseCase(fakeTarefaRepository);

        CriarTarefaUseCase.executar("Estudar Testes Com Junit");

        assertEquals(1, fakeTarefaRepository.listarTodos().size());
        assertEquals("Estudar Testes Com Junit", fakeTarefaRepository.listarTodos().get(0).getDescricao());
    }

    @Test
    public void deveCriarVariasTarefas() {
        FakeTarefaRepository fakeTarefaRepository = new FakeTarefaRepository();
        CriarTarefaUseCase criarTarefaUseCase = new CriarTarefaUseCase(fakeTarefaRepository);

        criarTarefaUseCase.executar("Tarefa 1");
        criarTarefaUseCase.executar("Tarefa 2");

        assertEquals(2, fakeTarefaRepository.listarTodos().size());
    }
}
