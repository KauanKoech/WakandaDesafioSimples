package com.wakanda.desafiosimples.funcionario.api;

import com.wakanda.desafiosimples.funcionario.application.FuncionarioNaoEncontradoException;
import com.wakanda.desafiosimples.funcionario.application.FuncionarioService;
import com.wakanda.desafiosimples.funcionario.domain.Funcionario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FuncionarioController.class)
class FuncionarioControllerTest {

    private static final String VALIDO = """
            {"nome":"Ana","designacao":"Dev","salario":5000,"telefone":"11999990000","endereco":"Rua A"}
            """;

    private static final String INVALIDO = """
            {"nome":" ","designacao":"Dev","salario":-1,"telefone":"11999990000","endereco":"Rua A"}
            """;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FuncionarioService service;

    private final Funcionario ana =
            new Funcionario(1L, "Ana", "Dev", new BigDecimal("5000"), "11999990000", "Rua A");

    @Test
    void deveCriarERetornar201ComLocation() throws Exception {
        when(service.criar("Ana", "Dev", new BigDecimal("5000"), "11999990000", "Rua A")).thenReturn(ana);

        mockMvc.perform(post("/funcionarios").contentType(MediaType.APPLICATION_JSON).content(VALIDO))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/funcionarios/1"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Ana"));
    }

    @Test
    void deveRetornar400SemChamarServiceQuandoCriacaoInvalida() throws Exception {
        mockMvc.perform(post("/funcionarios").contentType(MediaType.APPLICATION_JSON).content(INVALIDO))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }

    @Test
    void deveBuscarPorId() throws Exception {
        when(service.buscarPorId(1L)).thenReturn(ana);

        mockMvc.perform(get("/funcionarios/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ana"));
    }

    @Test
    void deveListar() throws Exception {
        when(service.listar()).thenReturn(List.of(ana));

        mockMvc.perform(get("/funcionarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void deveAtualizar() throws Exception {
        when(service.atualizar(1L, "Ana", "Dev", new BigDecimal("5000"), "11999990000", "Rua A"))
                .thenReturn(ana);

        mockMvc.perform(put("/funcionarios/1").contentType(MediaType.APPLICATION_JSON).content(VALIDO))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void deveRetornar400SemChamarServiceQuandoAtualizacaoInvalida() throws Exception {
        mockMvc.perform(put("/funcionarios/1").contentType(MediaType.APPLICATION_JSON).content(INVALIDO))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }

    @Test
    void deveExcluirERetornar204() throws Exception {
        mockMvc.perform(delete("/funcionarios/1"))
                .andExpect(status().isNoContent());

        verify(service).excluir(1L);
    }

    @Test
    void deveRetornar404QuandoFuncionarioNaoExiste() throws Exception {
        when(service.buscarPorId(99L)).thenThrow(new FuncionarioNaoEncontradoException(99L));

        mockMvc.perform(get("/funcionarios/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.detail").value("Funcionário não encontrado: 99"));
    }

    @Test
    void deveInformarCadaCampoInvalido() throws Exception {
        mockMvc.perform(post("/funcionarios").contentType(MediaType.APPLICATION_JSON).content(INVALIDO))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.errors.nome").exists())
                .andExpect(jsonPath("$.errors.salario").exists());
    }

    @Test
    void naoDeveVazarDetalhesEmErroInesperado() throws Exception {
        when(service.listar()).thenThrow(new IllegalStateException("segredo interno"));

        mockMvc.perform(get("/funcionarios"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string(not(containsString("segredo interno"))));
    }

    @Test
    void deveManter400ParaJsonMalFormado() throws Exception {
        mockMvc.perform(post("/funcionarios").contentType(MediaType.APPLICATION_JSON).content("{"))
                .andExpect(status().isBadRequest());
    }
}
