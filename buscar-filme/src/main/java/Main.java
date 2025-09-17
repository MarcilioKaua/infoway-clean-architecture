package main.java;

import main.java.application.usecase.BuscarFilmePorTituloUseCase;
import main.java.domain.entity.Filme;
import main.java.domain.exception.FilmeNaoEncontradoException;
import main.java.domain.repository.FilmeRepository;
import main.java.infrastructure.repository.FilmeRepositoryEmMemoria;

public class Main {
    public static void main(String[] args) {
        FilmeRepository repo = new FilmeRepositoryEmMemoria();
        BuscarFilmePorTituloUseCase buscarFilme = new BuscarFilmePorTituloUseCase(repo);

        try {
            Filme filme = buscarFilme.executar("Matrix");
            System.out.println("Filme encontrado: " + filme);

            Filme naoExiste = buscarFilme.executar("Avatar");
            System.out.println("Filme encontrado: " + naoExiste);
        } catch (FilmeNaoEncontradoException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}