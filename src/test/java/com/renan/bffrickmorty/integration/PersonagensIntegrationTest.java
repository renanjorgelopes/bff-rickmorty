package com.renan.bffrickmorty.integration;

import com.renan.bffrickmorty.client.RickMortyCharactersResponse;
import com.renan.bffrickmorty.client.RickMortyClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PersonagensIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RickMortyClient client;

    @Test
    void deveRetornarListaDePersonagensDaPagina() throws Exception {
        // adapte o "new RickMortyCharacter" para o seu tipo real se necessário
        var apiResponse = new RickMortyCharactersResponse(
                List.of(
                        new com.renan.bffrickmorty.client.RickMortyCharacter(1, "Rick Sanchez"),
                        new com.renan.bffrickmorty.client.RickMortyCharacter(2, "Morty Smith")
                )
        );

        when(client.buscarPersonagensPorPagina(1)).thenReturn(apiResponse);

        mockMvc.perform(get("/personagens").param("page", "1"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.results.length()").value(2))
                .andExpect(jsonPath("$.results[0].id").value(1))
                .andExpect(jsonPath("$.results[0].nome").value("Rick Sanchez"));
    }
}
