package main.java.domain.entity;

public class Funcionario {
    private String nome;
    private String cargo;
    private double salario;

    public Funcionario(String nome, String cargo, double salario) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    public java.lang.String getNome() {
        return nome;
    }

    public java.lang.String getCargo() {
        return cargo;
    }

    public double getSalario() {
        return salario;
    }
}
