package test.java.application.usecase;

import main.java.application.usecase.CadastrarQuartoUseCase;
import main.java.domain.entity.Quarto;
import main.java.domain.repository.QuartoRepository;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class CadastrarQuartoUseCaseTest {

    static class FakeQuartoRepository implements QuartoRepository {
        List<Quarto> quartosSalvos = new ArrayList<>();

        @Override
        public void salvar(Quarto quarto) {
            quartosSalvos.add(quarto);
        }

        @Override
        public List<Quarto> listarTodos() {
            return quartosSalvos;
        }

        @Override
        public Optional<Quarto> buscarPorNumero(int numero) {
            return quartosSalvos.stream()
                    .filter(q -> q.getNumero() == numero)
                    .findFirst();
        }
    }

    private FakeQuartoRepository quartoRepository;
    private CadastrarQuartoUseCase cadastrarQuartoUseCase;

    @Before
    public void setup() {
        quartoRepository = new FakeQuartoRepository();
        cadastrarQuartoUseCase = new CadastrarQuartoUseCase(quartoRepository);
    }

    @Test
    public void deveCadastrarQuarto() {
        cadastrarQuartoUseCase.executar(101, "Luxo");

        assertEquals(1, quartoRepository.quartosSalvos.size());
        Quarto quarto = quartoRepository.quartosSalvos.get(0);
        assertEquals(101, quarto.getNumero());
        assertEquals("Luxo", quarto.getTipo());
    }
}
