package test.java.application.usecase;

import main.java.application.dto.QuartoDTO;
import main.java.application.usecase.ListarQuartosUseCase;
import main.java.domain.entity.Quarto;
import main.java.domain.enums.Status;
import main.java.domain.repository.QuartoRepository;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;
public class ListarQuartosUseCaseTest {

    static class FakeQuartoRepository implements QuartoRepository {
        @Override
        public void salvar(Quarto quarto) {}

        @Override
        public List<Quarto> listarTodos() {
            return Arrays.asList(
                    new Quarto(101, "Luxo"),
                    new Quarto(102, "Simples")
            );
        }

        @Override
        public Optional<Quarto> buscarPorNumero(int numero) {
            return listarTodos().stream()
                    .filter(q -> q.getNumero() == numero)
                    .findFirst();
        }
    }

    private ListarQuartosUseCase listarQuartosUseCase;

    @Before
    public void setup() {
        listarQuartosUseCase = new ListarQuartosUseCase(new FakeQuartoRepository());
    }

    @Test
    public void deveListarQuartos() {
        List<QuartoDTO> quartos = listarQuartosUseCase.executar();

        assertEquals(2, quartos.size());

        QuartoDTO primeiroQuarto = quartos.get(0);
        assertEquals(101, primeiroQuarto.getNumero());
        assertEquals("Luxo", primeiroQuarto.getTipo());
        assertEquals(Status.DISPONIVEL, primeiroQuarto.getStatus());
    }
}
