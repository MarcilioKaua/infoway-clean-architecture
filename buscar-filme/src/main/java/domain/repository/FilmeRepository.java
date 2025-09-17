package main.java.domain.repository;

import main.java.domain.entity.Filme;
import java.util.Optional;

public interface FilmeRepository {
    Optional<Filme> buscarPorTitulo(String titulo);
}
