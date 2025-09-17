package main.java;

import main.java.application.dto.FuncionarioDTO;
import main.java.application.usecase.ListarFuncionariosUseCase;
import main.java.domain.repository.FuncionarioRepository;
import main.java.infrastructure.repository.FuncionarioRepositoryEmMemoria;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        FuncionarioRepository funcionarioRepository = new FuncionarioRepositoryEmMemoria();
        ListarFuncionariosUseCase listarFuncionarios = new ListarFuncionariosUseCase(funcionarioRepository);

        List<FuncionarioDTO> funcionarios = listarFuncionarios.executar();

        funcionarios.forEach(System.out::println);
    }
}