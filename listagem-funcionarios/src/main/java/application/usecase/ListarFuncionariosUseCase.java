package main.java.application.usecase;

import main.java.application.dto.FuncionarioDTO;
import main.java.domain.entity.Funcionario;
import main.java.domain.repository.FuncionarioRepository;
import java.util.List;
import java.util.stream.Collectors;

public class ListarFuncionariosUseCase {

    private final FuncionarioRepository funcionarioRepository;

    public ListarFuncionariosUseCase(FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }

    public List<FuncionarioDTO> executar() {
        List<Funcionario> funcionarios = funcionarioRepository.listarTodos();
        return funcionarios.stream()
                .map(f -> new FuncionarioDTO(f.getNome(), f.getCargo(), f.getSalario()))
                .collect(Collectors.toList());
    }
}
