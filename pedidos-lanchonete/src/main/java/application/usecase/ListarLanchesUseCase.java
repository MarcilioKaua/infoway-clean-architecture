package main.java.application.usecase;

import main.java.application.dto.LancheDTO;
import main.java.domain.entity.Lanche;
import main.java.domain.repository.LancheRepository;
import java.util.List;
import java.util.stream.Collectors;

public class ListarLanchesUseCase {

    private final LancheRepository repository;

    public ListarLanchesUseCase(LancheRepository repository) {
        this.repository = repository;
    }

    public List<LancheDTO> executar() {
        List<Lanche> lanches = repository.listarTodos();
        return lanches.stream()
                .map(l -> new LancheDTO(l.getNome(), l.getPreco(), l.isDisponivel()))
                .collect(Collectors.toList());
    }
}
