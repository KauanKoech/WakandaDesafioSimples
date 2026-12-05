package com.wakanda.desafiosimples.funcionario.application;

import com.wakanda.desafiosimples.funcionario.domain.Funcionario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FuncionarioServiceTest {

    @Mock
    private FuncionarioRepository repository;

    @InjectMocks
    private FuncionarioService service;

    private final Funcionario existente =
            new Funcionario(1L, "Ana", "Dev", new BigDecimal("5000"), "11999990000", "Rua A");

    @Test
    void deveCriarFuncionarioSemIdParaORepositorioGerar() {
        when(repository.save(any())).thenAnswer(chamada -> chamada.getArgument(0));

        Funcionario criado = service.criar("Ana", "Dev", new BigDecimal("5000"), "11999990000", "Rua A");

        assertNull(criado.getId());
        assertEquals("Ana", criado.getNome());
    }

    @Test
    void deveBuscarFuncionarioExistente() {
        when(repository.findById(1L)).thenReturn(Optional.of(existente));

        assertSame(existente, service.buscarPorId(1L));
    }

    @Test
    void deveFalharAoBuscarIdInexistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(FuncionarioNaoEncontradoException.class, () -> service.buscarPorId(99L));
    }

    @Test
    void deveListarFuncionarios() {
        when(repository.findAll()).thenReturn(List.of(existente));

        assertEquals(List.of(existente), service.listar());
    }

    @Test
    void deveSubstituirTodosOsDadosAoAtualizar() {
        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(any())).thenAnswer(chamada -> chamada.getArgument(0));

        Funcionario atualizado =
                service.atualizar(1L, "Bia", "Tech Lead", new BigDecimal("9000"), "11888880000", "Rua B");

        assertEquals(1L, atualizado.getId());
        assertEquals("Bia", atualizado.getNome());
        assertEquals("Tech Lead", atualizado.getDesignacao());
        assertEquals(new BigDecimal("9000"), atualizado.getSalario());
        assertEquals("11888880000", atualizado.getTelefone());
        assertEquals("Rua B", atualizado.getEndereco());
    }

    @Test
    void naoDeveSalvarAoAtualizarIdInexistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(FuncionarioNaoEncontradoException.class,
                () -> service.atualizar(99L, "Bia", "Dev", new BigDecimal("9000"), "11888880000", "Rua B"));
        verify(repository, never()).save(any());
    }

    @Test
    void deveExcluirFuncionarioExistente() {
        when(repository.findById(1L)).thenReturn(Optional.of(existente));

        service.excluir(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void naoDeveExcluirIdInexistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(FuncionarioNaoEncontradoException.class, () -> service.excluir(99L));
        verify(repository, never()).deleteById(any());
    }
}
