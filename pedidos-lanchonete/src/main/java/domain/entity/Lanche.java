package main.java.domain.entity;

public class Lanche {
    private final String nome;
    private final double preco;
    private boolean disponivel;

    public Lanche(String nome, double preco, boolean disponivel) {
        this.nome = nome;
        this.preco = preco;
        this.disponivel = disponivel;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public boolean isDisponivel() { return disponivel; }

    public void tornarIndisponivel() { this.disponivel = false; }
    public void tornarDisponivel() { this.disponivel = true; }
}
