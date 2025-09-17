package main.java.infrastructure.repository;

import main.java.domain.entity.Filme;
import main.java.domain.repository.FilmeRepository;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FilmeRepositoryEmMemoria implements FilmeRepository {

    private List<Filme> filmes = Arrays.asList(
            new Filme("Matrix", "Ficção Científica", 1999),
            new Filme("O Senhor dos Anéis", "Fantasia", 2001),
            new Filme("Harry Potter", "Ficção Científica", 2003)
    );

    public Optional<Filme> buscarPorTitulo(String titulo) {
        return filmes.stream()
                .filter(f -> f.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }
}
