package main.java.application.usecase;

import main.java.domain.entity.Lanche;
import main.java.domain.repository.LancheRepository;

public class CadastrarLancheUseCase {

    private final LancheRepository lancheRepository;

    public CadastrarLancheUseCase(LancheRepository lancheRepository) {
        this.lancheRepository = lancheRepository;
    }

    public void executar(String nome, double preco, boolean disponivel) {
        Lanche lanche = new Lanche(nome, preco, disponivel);
        lancheRepository.salvar(lanche);
    }
}
