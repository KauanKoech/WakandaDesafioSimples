package com.wakanda.desafiosimples.funcionario.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    private Funcionario funcionarioValidoSemId() {
        return new Funcionario(null, "Kauan", "DevPleno", new BigDecimal("8200"), "49999886598", "Rua Lages SC");
    }

    private Funcionario funcionarioValidoComId() {
        return new Funcionario(22L, "Kauan", "DevPleno", new BigDecimal("8200"), "49999886598", "Rua Lages SC");
    }



    @Test
    void deveCriarFuncionarioValido(){
        var f = funcionarioValidoSemId();

        assertNotNull(f);
        assertNull(f.getId(), "id deve ser null até salvamento");
    }

    @Test
    void deveAtribuirIdComWithId(){
        Funcionario original = funcionarioValidoSemId();
        Funcionario comId = original.withId(22L);

        assertEquals(22L,comId.getId());
        assertEquals(original.getNome(), comId.getNome());
        assertEquals(original.getDesignacao(), comId.getDesignacao());
        assertEquals(original.getSalario(), comId.getSalario());
        assertEquals(original.getTelefone(), comId.getTelefone());
        assertEquals(original.getEndereco(), comId.getEndereco());
        assertNotSame(original, comId, "withId deve retornar nova instância");
    }

    @Test
    void deveLancarExcecaoQuandoIdJaAtribuido(){
        assertThrows(IllegalArgumentException.class, () -> funcionarioValidoComId().withId(22L));
    }

    @Test
    void deveRejeitarWithIdNulo(){
        assertThrows(NullPointerException.class, () -> funcionarioValidoSemId().withId(null));
    }

    @Test
    void deveRejeitarNomeNulo(){
        assertThrows(NullPointerException.class, () ->
            new Funcionario(null, null, "DevPleno", new BigDecimal("8200"), "49999886598", "Rua Lages SC"));
    }

    @Test
    void deveRejeitarNomeEmBranco(){
        assertThrows(IllegalArgumentException.class, () ->
            new Funcionario(null, "   ", "DevPleno", new BigDecimal("8200"), "49999886598", "Rua Lages SC"));
    }

    @Test
    void deveRejeitarDesignacaoNula(){
        assertThrows(NullPointerException.class, () ->
            new Funcionario(null, "Kauan", null, new BigDecimal("8200"), "49999886598", "Rua Lages SC"));
    }

    @Test
    void deveRejeitarDesignacaoEmBranco(){
        assertThrows(IllegalArgumentException.class, () ->
            new Funcionario(null, "Kauan", " ", new BigDecimal("8200"), "49999886598", "Rua Lages SC"));
    }

    @Test
    void deveRejeitarTelefoneNulo(){
        assertThrows(NullPointerException.class, () ->
            new Funcionario(null, "Kauan", "DevPleno", new BigDecimal("8200"), null, "Rua Lages SC"));
    }

    @Test
    void deveRejeitarTelefoneEmBranco(){
        assertThrows(IllegalArgumentException.class, () ->
            new Funcionario(null, "Kauan", "DevPleno", new BigDecimal("8200"), " ", "Rua Lages SC"));
    }

    @Test
    void deveRejeitarEnderecoNulo(){
        assertThrows(NullPointerException.class, () ->
            new Funcionario(null, "Kauan", "DevPleno", new BigDecimal("8200"), "49999886598", null));
    }

    @Test
    void deveRejeitarEnderecoEmBranco(){
        assertThrows(IllegalArgumentException.class, () ->
            new Funcionario(null, "Kauan", "DevPleno", new BigDecimal("8200"), "49999886598", " "));
    }

    @Test
    void deveRejeitarSalarioNulo(){
        assertThrows(NullPointerException.class, () ->
            new Funcionario(null, "Kauan", "DevPleno", null, "49999886598", "Rua Lages SC"));
    }

    @Test
    void deveRejeitarSalarioZerado(){
        assertThrows(IllegalArgumentException.class, () ->
            new Funcionario(null, "Kauan", "DevPleno", BigDecimal.ZERO, "49999886598", "Rua Lages SC"));

    }

    @Test
    void deveRejeitarSalarioNegativo(){
        assertThrows(IllegalArgumentException.class, () ->
            new Funcionario(null, "Kauan", "DevPleno", new BigDecimal("-1"), "49999886598", "Rua Lages SC"));

    }
}
