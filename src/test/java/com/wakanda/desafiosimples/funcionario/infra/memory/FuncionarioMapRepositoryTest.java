package com.wakanda.desafiosimples.funcionario.infra.memory;

import com.wakanda.desafiosimples.funcionario.domain.Funcionario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

class FuncionarioMapRepositoryTest {

    private Funcionario funcionarioValidoSemId() {
        return new Funcionario(null, "Kauan", "DevPleno", new BigDecimal("8200"), "49999886598", "Rua Lages SC");
    }

    @Test
    void deveSalvarFuncionarioEGerarId() {
        //preparando os dados do test
        Funcionario funcionario = funcionarioValidoSemId();
        FuncionarioMapRepository funcionarioMapRepository = new FuncionarioMapRepository();

        //ação a ser validada
        Funcionario funcionarioSalvo = funcionarioMapRepository.save(funcionario);

        //validação
        assertNull(funcionario.getId());
        assertNotNull(funcionarioSalvo.getId());

        //Ação do Map a ser validada
        Funcionario encontrado = funcionarioMapRepository
            .findById(funcionarioSalvo.getId())
            .orElseThrow();

        //Validação do Map
        assertEquals(funcionarioSalvo.getId(), encontrado.getId());
        assertEquals(funcionario.getNome(), encontrado.getNome());
    }

    @Test
    void deveRetornarVazioQuandoIdNaoExiste() {
        // Preparar: criar um repositorio vazio
        FuncionarioMapRepository funcionarioMapRepository = new FuncionarioMapRepository();

        // Agir: consultar um ID que nao foi cadastrado
        Optional<Funcionario> resultado = funcionarioMapRepository.findById(2L);

        // Verificar: confirmar que o resultado esta vazio
        assertTrue(resultado.isEmpty());
    }

    @Test
    void deveExcluirFuncionarioExistente() {
        // Preparar: criar o repositorio e salvar um funcionario
        FuncionarioMapRepository funcionarioMapRepository = new FuncionarioMapRepository();
        Funcionario funcionarioValido = funcionarioValidoSemId();
        Funcionario funcionarioSalvo = funcionarioMapRepository.save(funcionarioValido);

        // Agir: excluir usando o ID do funcionario salvo
        funcionarioMapRepository.deleteById(funcionarioSalvo.getId());

        // Verificar: consultar esse ID e confirmar que esta vazio
        Optional<Funcionario> resultado = funcionarioMapRepository.findById(funcionarioSalvo.getId());
        assertTrue(resultado.isEmpty());
    }

    @Test
    void deveListarFuncionariosSalvos() {
        // Preparar: criar o repositorio e salvar dois funcionarios
        FuncionarioMapRepository funcionarioMapRepository = new FuncionarioMapRepository();
        Funcionario funcionarioValido = new Funcionario(null, "Kauan", "DevPleno", new BigDecimal("8200"), "49999886598", "Rua Lages SC");
        Funcionario funcionarioValido2 = new Funcionario(null, "Joao", "DevPleno", new BigDecimal("9200"), "49999874580", "Rua Lages SC");
        Funcionario funcionarioSalvo1 = funcionarioMapRepository.save(funcionarioValido);
        Funcionario funcionarioSalvo2 =funcionarioMapRepository.save(funcionarioValido2);

        // Agir: chamar findAll e guardar a lista retornada
        List<Funcionario> encontrados = funcionarioMapRepository.findAll();

        // Verificar: conferir a quantidade e a presenca dos dois funcionarios
        assertEquals(2, encontrados.size());
        assertTrue(encontrados.contains(funcionarioSalvo1));
        assertTrue(encontrados.contains(funcionarioSalvo2));
    }

    @Test
    void deveRetornarListaVaziaQuandoNaoHaFuncionarios() {
        // Preparar: criar um repositorio vazio
        FuncionarioMapRepository funcionarioMapRepository = new FuncionarioMapRepository();

        // Agir: chamar findAll e guardar o retorno
        List<Funcionario> encontrados = funcionarioMapRepository.findAll();

        // Verificar: confirmar que a lista esta vazia
        assertTrue(encontrados.isEmpty());
    }

    @Test
    void deveAtualizarFuncionarioExistente() {
        // Preparar: salvar um funcionario e guardar o retorno
        FuncionarioMapRepository funcionarioMapRepository = new FuncionarioMapRepository();
        Funcionario funcionarioValido = funcionarioValidoSemId();
        Funcionario funcionarioSalvo = funcionarioMapRepository.save(funcionarioValido);

        // Criar outro Funcionario com o mesmo ID e salario diferente
        Funcionario funcionarioSalarioAtualizado = new Funcionario(
            funcionarioSalvo.getId(),
            funcionarioSalvo.getNome(),
            funcionarioSalvo.getDesignacao(),
            new BigDecimal("10000"),
            funcionarioSalvo.getTelefone(),
            funcionarioSalvo.getEndereco());

        // Agir: salvar esse objeto com os dados alterados
        funcionarioMapRepository.save(funcionarioSalarioAtualizado);

        // Verificar: consultar pelo ID original e conferir o novo salario
        Funcionario funcionarioConsultadoPosAtualizacao = funcionarioMapRepository.findById(funcionarioSalvo.getId()).orElseThrow();
        assertEquals(new BigDecimal("10000"), funcionarioConsultadoPosAtualizacao.getSalario());

        // Verificar: a listagem deve continuar contendo apenas um funcionario
        assertEquals(1,funcionarioMapRepository.findAll().size());
    }

    @Test
    void deveRejeitarAtualizacaoDeFuncionarioInexistente() {
        // Preparar: criar um repositorio vazio
        FuncionarioMapRepository funcionarioMapRepository = new FuncionarioMapRepository();

        // Criar um funcionario valido com ID 99L, sem salva-lo antes
        Funcionario funcionarioNaoCadastrado = new Funcionario(99L, "Kauan", "DevPleno", new BigDecimal("8200"), "49999886598", "Rua Lages SC");

        // Agir e verificar: save deve lançar IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> funcionarioMapRepository.save(funcionarioNaoCadastrado));

        // Verificar: o repositorio deve continuar vazio
        assertEquals(0,funcionarioMapRepository.findAll().size());
    }
}
