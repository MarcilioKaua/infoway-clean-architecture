package test.java.application.usecase;

import main.java.application.dto.LancheDTO;
import main.java.application.usecase.ListarLanchesUseCase;
import main.java.domain.entity.Lanche;
import main.java.domain.repository.LancheRepository;
import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.*;

public class ListarLanchesUseCaseTest {

    static class FakeLancheRepository implements LancheRepository {
        private final List<Lanche> lanches;

        FakeLancheRepository(List<Lanche> lanches) {
            this.lanches = lanches;
        }

        @Override
        public void salvar(Lanche lanche) { }

        @Override
        public List<Lanche> listarTodos() {
            return lanches;
        }
    }

    @Test
    public void deveListarTodosOsLanches() {
        FakeLancheRepository fakeLancheRepository = new FakeLancheRepository(Arrays.asList(
                new Lanche("X-Salada", 10.0, true),
                new Lanche("Batata", 6.0, true)
        ));
        ListarLanchesUseCase listarLanchesUseCase = new ListarLanchesUseCase(fakeLancheRepository);

        List<LancheDTO> lanches = listarLanchesUseCase.executar();

        assertEquals(2, lanches.size());
    }

    @Test
    public void deveRetornarListaVaziaSeNaoHouverLanches() {
        FakeLancheRepository fakeLancheRepository = new FakeLancheRepository(List.of());
        ListarLanchesUseCase listarLanchesUseCase = new ListarLanchesUseCase(fakeLancheRepository);

        List<LancheDTO> lanches = listarLanchesUseCase.executar();

        assertTrue(lanches.isEmpty());
    }
}
