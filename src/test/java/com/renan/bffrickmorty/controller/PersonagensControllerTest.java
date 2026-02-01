package com.renan.bffrickmorty.controller;

import com.renan.bffrickmorty.dto.PersonagemResponse;
import com.renan.bffrickmorty.dto.PersonagensPageResponse;
import com.renan.bffrickmorty.service.PersonagensService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PersonagensController.class)
class PersonagensControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PersonagensService service;

    @Test
    void listar_deveRetornarPageELista() throws Exception {
        when(service.listarPorPagina(1)).thenReturn(
                new PersonagensPageResponse(1, List.of(
                        new PersonagemResponse(1, "Rick Sanchez"),
                        new PersonagemResponse(2, "Morty Smith")
                ))
        );

        mockMvc.perform(get("/personagens").param("page", "1"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.results.length()").value(2))
                .andExpect(jsonPath("$.results[0].id").value(1))
                .andExpect(jsonPath("$.results[0].nome").value("Rick Sanchez"));
    }

    @Test
    void buscar_deveRetornarUmPersonagem() throws Exception {
        when(service.buscarPorNome("rick")).thenReturn(
                new PersonagemResponse(1, "Rick Sanchez")
        );

        mockMvc.perform(get("/personagens/rick"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Rick Sanchez"));
    }
}

