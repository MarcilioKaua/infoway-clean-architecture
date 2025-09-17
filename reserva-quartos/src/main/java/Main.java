package main.java;

import main.java.application.dto.QuartoDTO;
import main.java.application.usecase.CadastrarQuartoUseCase;
import main.java.application.usecase.ListarQuartosUseCase;
import main.java.application.usecase.ReservarQuartoUseCase;
import main.java.domain.exception.QuartoIndisponivelException;
import main.java.domain.repository.QuartoRepository;
import main.java.infrastructure.repository.QuartoRepositoryEmMemoria;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        QuartoRepository quartoRepository = new QuartoRepositoryEmMemoria();

        CadastrarQuartoUseCase cadastrar = new CadastrarQuartoUseCase(quartoRepository);
        ListarQuartosUseCase listar = new ListarQuartosUseCase(quartoRepository);
        ReservarQuartoUseCase reservar = new ReservarQuartoUseCase(quartoRepository);

        cadastrar.executar(101, "Standard");
        cadastrar.executar(102, "Luxo");

        System.out.println("Lista inicial:");
        imprimirQuartos(listar.executar());

        try {
            reservar.executar(101);
            System.out.println("\nApós Reversar Quarto 101: ");
            imprimirQuartos(listar.executar());

            reservar.executar(101);
        } catch (QuartoIndisponivelException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    private static void imprimirQuartos(List<QuartoDTO> quartos) {
        quartos.forEach(System.out::println);
    }
}