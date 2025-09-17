package main.java;

import main.java.application.usecase.CadastrarAlunoUseCase;
import main.java.domain.repository.AlunoRepository;
import main.java.infastructure.repository.AlunoRepositoryEmMemoria;

public class Main {
    public static void main(String[] args) {
        AlunoRepository alunoRepository = new AlunoRepositoryEmMemoria();
        CadastrarAlunoUseCase cadastrarAluno = new CadastrarAlunoUseCase(alunoRepository);

        cadastrarAluno.executar("1", "Arthur Silva", "Letras");

        System.out.println("Aluno Cadastrado: " + alunoRepository.buscarAlunoPorId("1").getNome());
    }
}