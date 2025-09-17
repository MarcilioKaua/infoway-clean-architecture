package main.java.application.dto;

public class LancheDTO {
    private final String nome;
    private final double preco;
    private final boolean disponivel;

    public LancheDTO(String nome, double preco, boolean disponivel) {
        this.nome = nome;
        this.preco = preco;
        this.disponivel = disponivel;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    @Override
    public String toString() {
        return nome + " - R$ " + preco + " (" + (disponivel ? "Disponível" : "Indisponível") + ")";
    }
}
