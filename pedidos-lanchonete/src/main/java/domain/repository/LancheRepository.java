package main.java.domain.repository;

import main.java.domain.entity.Lanche;
import java.util.List;

public interface LancheRepository {
    void salvar(Lanche lanche);
    List<Lanche> listarTodos();
}
