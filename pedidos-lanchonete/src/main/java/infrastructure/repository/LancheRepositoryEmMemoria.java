package main.java.infrastructure.repository;

import main.java.domain.entity.Lanche;
import main.java.domain.repository.LancheRepository;
import java.util.List;
import java.util.ArrayList;

public class LancheRepositoryEmMemoria implements LancheRepository {

    private final List<Lanche> lanches = new ArrayList<>();

    @Override
    public void salvar(Lanche lanche) {
        lanches.add(lanche);
    }

    @Override
    public List<Lanche> listarTodos() {
        return new ArrayList<>(lanches);
    }
}
