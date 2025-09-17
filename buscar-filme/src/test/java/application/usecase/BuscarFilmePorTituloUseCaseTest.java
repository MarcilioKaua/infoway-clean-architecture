package test.java.application.usecase;

import main.java.application.usecase.BuscarFilmePorTituloUseCase;
import main.java.domain.entity.Filme;
import main.java.domain.exception.FilmeNaoEncontradoException;
import main.java.domain.repository.FilmeRepository;
import org.junit.Test;

import java.util.Optional;

import static org.junit.Assert.*;
public class BuscarFilmePorTituloUseCaseTest {

    static class FakeFilmeRepository implements FilmeRepository {
        @Override
        public Optional<Filme> buscarPorTitulo(String titulo) {
            return Optional.empty();
        }
    }

    @Test
    public void deveLancarExcecaoQuandoFilmeNaoEncontrado() {
        FilmeRepository filmeRepository = new FakeFilmeRepository();
        BuscarFilmePorTituloUseCase buscarFilmePorTituloUseCase = new BuscarFilmePorTituloUseCase(filmeRepository);

        try {
            buscarFilmePorTituloUseCase.executar("Filme Inexistente");
            fail("Era esperado um FilmeNaoEncontradoException");
        } catch (FilmeNaoEncontradoException ex) {
            assertTrue(ex.getMessage().contains("Filme Inexistente"));
        }
    }
}
