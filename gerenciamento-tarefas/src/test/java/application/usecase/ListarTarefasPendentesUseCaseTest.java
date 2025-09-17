package test.java.application.usecase;

import main.java.application.usecase.ListarTarefasPendentesUseCase;
import main.java.domain.entity.Tarefa;
import main.java.domain.enums.StatusTarefa;
import main.java.domain.repository.TarefaRepository;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class ListarTarefasPendentesUseCaseTest {

    static class FakeTarefaRepository implements TarefaRepository {
        private final List<Tarefa> tarefas;

        FakeTarefaRepository(List<Tarefa> tarefas) {
            this.tarefas = tarefas;
        }

        @Override
        public void salvar(Tarefa tarefa) { }

        @Override
        public List<Tarefa> listarTodos() {
            return tarefas;
        }
    }

    @Test
    public void deveListarSomenteTarefasPendentes() {
        Tarefa tarefaPendente = new Tarefa("Ler livro");
        Tarefa tarefaConcluida = new Tarefa("Ir ao mercado");
        tarefaConcluida.concluir();

        FakeTarefaRepository fakeTarefaRepository = new FakeTarefaRepository(Arrays.asList(tarefaPendente, tarefaConcluida));
        ListarTarefasPendentesUseCase useCase = new ListarTarefasPendentesUseCase(fakeTarefaRepository);

        List<Tarefa> tarefasPendentes = useCase.executar();

        assertEquals(1, tarefasPendentes.size());
        assertEquals(StatusTarefa.PENDENTE, tarefasPendentes.get(0).getStatus());
    }

    @Test
    public void deveRetornarListaVaziaQuandoNaoExistiremTarefasPendentes() {
        Tarefa tarefaConcluida = new Tarefa("Estudar");
        tarefaConcluida.concluir();

        FakeTarefaRepository fakeTarefaRepository = new FakeTarefaRepository(Arrays.asList(tarefaConcluida));
        ListarTarefasPendentesUseCase listarTarefasPendentesUseCase = new ListarTarefasPendentesUseCase(fakeTarefaRepository);

        List<Tarefa> pendentes = listarTarefasPendentesUseCase.executar();
        assertTrue(pendentes.isEmpty());
    }
}
