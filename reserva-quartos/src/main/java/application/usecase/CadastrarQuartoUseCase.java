package main.java.application.usecase;

import main.java.domain.entity.Quarto;
import main.java.domain.repository.QuartoRepository;

public class CadastrarQuartoUseCase {

    private final QuartoRepository quartoRepository;

    public CadastrarQuartoUseCase(QuartoRepository quartoRepository) {
        this.quartoRepository = quartoRepository;
    }

    public void executar(int numero, String tipo) {
        Quarto quarto = new Quarto(numero, tipo);
        quartoRepository.salvar(quarto);
    }
}
