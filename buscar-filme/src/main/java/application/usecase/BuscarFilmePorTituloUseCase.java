package main.java.application.usecase;

import main.java.domain.entity.Filme;
import main.java.domain.exception.FilmeNaoEncontradoException;
import main.java.domain.repository.FilmeRepository;

public class BuscarFilmePorTituloUseCase {

    private final FilmeRepository filmeRepository;

    public BuscarFilmePorTituloUseCase(FilmeRepository filmeRepository) {
        this.filmeRepository = filmeRepository;
    }

    public Filme executar(String titulo) {
        return filmeRepository.buscarPorTitulo(titulo)
                .orElseThrow(() -> new FilmeNaoEncontradoException(titulo));
    }
}
