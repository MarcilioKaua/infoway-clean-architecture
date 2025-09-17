package test.java.application.usecase;

import main.java.application.usecase.ReservarQuartoUseCase;
import main.java.domain.entity.Quarto;
import main.java.domain.enums.Status;
import main.java.domain.exception.QuartoIndisponivelException;
import main.java.domain.repository.QuartoRepository;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class ReservarQuartoUseCaseTest {

     static class FakeQuartoRepository implements QuartoRepository {
        List<Quarto> quartos = new ArrayList<>();

        @Override
        public void salvar(Quarto quarto) {
            quartos.removeIf(q -> q.getNumero() == quarto.getNumero());
            quartos.add(quarto);
        }

        @Override
        public List<Quarto> listarTodos() {
            return quartos;
        }

        @Override
        public Optional<Quarto> buscarPorNumero(int numero) {
            return quartos.stream()
                    .filter(q -> q.getNumero() == numero)
                    .findFirst();
        }
     }
     private FakeQuartoRepository quartoRepository;
     private ReservarQuartoUseCase reservarQuartoUseCase;

     @Before
     public void setup() {
        quartoRepository = new FakeQuartoRepository();
        quartoRepository.quartos.add(new Quarto(101, "Luxo"));
        reservarQuartoUseCase = new ReservarQuartoUseCase(quartoRepository);
     }

     @Test
     public void deveReservarQuartoDisponivel() {
        reservarQuartoUseCase.executar(101);

        Quarto quarto = quartoRepository.buscarPorNumero(101).get();
        assertEquals(Status.OCUPADO, quarto.getStatus());
     }

     @Test(expected = QuartoIndisponivelException.class)
     public void naoDeveReservarQuartoOcupado() {
        Quarto quarto = new Quarto(102, "Simples");
        quarto.reservar();
        quartoRepository.quartos.add(quarto);

        reservarQuartoUseCase.executar(102);
     }
}
