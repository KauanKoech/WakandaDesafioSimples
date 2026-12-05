package com.wakanda.desafiosimples.funcionario.application;

import com.wakanda.desafiosimples.funcionario.domain.Funcionario;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public Funcionario criar(String nome, String designacao, BigDecimal salario, String telefone, String endereco) {
        return repository.save(new Funcionario(null, nome, designacao, salario, telefone, endereco));
    }

    public Funcionario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new FuncionarioNaoEncontradoException(id));
    }

    public List<Funcionario> listar() {
        return repository.findAll();
    }

    public Funcionario atualizar(Long id, String nome, String designacao, BigDecimal salario, String telefone,
                                 String endereco) {
        buscarPorId(id);
        return repository.save(new Funcionario(id, nome, designacao, salario, telefone, endereco));
    }

    public void excluir(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }
}
