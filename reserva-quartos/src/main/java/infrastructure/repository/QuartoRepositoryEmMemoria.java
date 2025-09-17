package main.java.infrastructure.repository;

import main.java.domain.entity.Quarto;
import main.java.domain.repository.QuartoRepository;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import  java.util.Map;
import java.util.HashMap;

public class QuartoRepositoryEmMemoria implements QuartoRepository {

    private final Map<Integer, Quarto> db = new HashMap<>();

    @Override
    public void salvar(Quarto quarto) {
        db.put(quarto.getNumero(), quarto);
    }

    @Override
    public List<Quarto> listarTodos() {
        return new ArrayList<>(db.values());
    }

    @Override
    public Optional<Quarto> buscarPorNumero(int numero) {
        return Optional.ofNullable(db.get(numero));
    }
}
