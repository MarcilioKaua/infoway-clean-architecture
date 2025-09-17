package test.java.application.usecase;
import main.java.application.usecase.CadastrarLancheUseCase;
import main.java.domain.entity.Lanche;
import main.java.domain.repository.LancheRepository;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;

public class CadastrarLancheUseCaseTest {

    static class FakeLancheRepository implements LancheRepository {
        private final List<Lanche> lanches = new ArrayList<>();

        @Override
        public void salvar(Lanche lanche) {
            lanches.add(lanche);
        }

        @Override
        public List<Lanche> listarTodos() {
            return lanches;
        }
    }

    @Test
    public void deveCadastrarUmLanche() {
        FakeLancheRepository fakeLancheRepository = new FakeLancheRepository();
        CadastrarLancheUseCase cadastrarLancheUseCase = new CadastrarLancheUseCase(fakeLancheRepository);

        cadastrarLancheUseCase.executar("X-Burger", 12.5, true);

        assertEquals(1, fakeLancheRepository.listarTodos().size());
        assertEquals("X-Burger", fakeLancheRepository.listarTodos().get(0).getNome());
    }

    @Test
    public void deveCadastrarLancheIndisponivel() {
        FakeLancheRepository fakeLancheRepository = new FakeLancheRepository();
        CadastrarLancheUseCase cadastrarLancheUseCase = new CadastrarLancheUseCase(fakeLancheRepository);

        cadastrarLancheUseCase.executar("HotDog", 8.0, false);

        Lanche lanche = fakeLancheRepository.listarTodos().get(0);
        assertFalse(lanche.isDisponivel());
    }
}