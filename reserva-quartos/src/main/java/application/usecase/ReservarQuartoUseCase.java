package main.java.application.usecase;

import main.java.domain.entity.Quarto;
import main.java.domain.enums.Status;
import main.java.domain.exception.QuartoIndisponivelException;
import main.java.domain.repository.QuartoRepository;

public class ReservarQuartoUseCase {

    private final QuartoRepository quartoRepository;

    public ReservarQuartoUseCase(QuartoRepository quartoRepository) {
        this.quartoRepository = quartoRepository;
    }

    public void executar(int numero) {
        Quarto quarto = quartoRepository.buscarPorNumero(numero)
                .orElseThrow(() -> new IllegalArgumentException("Quarto não encontrado: " + numero));

        if (quarto.getStatus() == Status.OCUPADO) {
            throw new QuartoIndisponivelException(numero);
        }

        quarto.reservar();
        quartoRepository.salvar(quarto);
    }
}
