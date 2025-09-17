package main.java.application.usecase;

import main.java.application.dto.QuartoDTO;
import main.java.domain.entity.Quarto;
import main.java.domain.repository.QuartoRepository;
import java.util.List;
import java.util.stream.Collectors;

public class ListarQuartosUseCase {

    private final QuartoRepository quartoRepository;

    public ListarQuartosUseCase(QuartoRepository quartoRepository) {
        this.quartoRepository = quartoRepository;
    }

    public List<QuartoDTO> executar() {
        List<Quarto> quartos = quartoRepository.listarTodos();
        return quartos.stream()
                .map(q -> new QuartoDTO(q.getNumero(), q.getTipo(), q.getStatus()))
                .collect(Collectors.toList());
    }
}
