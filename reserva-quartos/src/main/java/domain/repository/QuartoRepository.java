package main.java.domain.repository;

import main.java.domain.entity.Quarto;
import java.util.List;
import java.util.Optional;

public interface QuartoRepository {
    void salvar(Quarto quarto);
    List<Quarto> listarTodos();
    Optional<Quarto> buscarPorNumero(int numero);
}
