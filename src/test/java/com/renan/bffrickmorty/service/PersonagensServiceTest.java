package com.renan.bffrickmorty.service;

import com.renan.bffrickmorty.client.RickMortyCharactersResponse;
import com.renan.bffrickmorty.client.RickMortyClient;
import com.renan.bffrickmorty.dto.PersonagemResponse;
import com.renan.bffrickmorty.dto.PersonagensPageResponse;
import org.junit.jupiter.api.Test;
import com.renan.bffrickmorty.client.RickMortyCharacter;


import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PersonagensServiceTest {

    @Test
    void deveListarPersonagensPorPagina() {
        // mock do client
        RickMortyClient client = mock(RickMortyClient.class);

        // resposta fake da API
        RickMortyCharactersResponse apiResponse =
                new RickMortyCharactersResponse(
                        List.of(
                                new RickMortyCharacter(1, "Rick Sanchez"),
                                new RickMortyCharacter(2, "Morty Smith")
                        )
                );


        when(client.buscarPersonagensPorPagina(1)).thenReturn(apiResponse);

        // service real usando o mock
        PersonagensService service = new PersonagensService(client);

        // execução
        PersonagensPageResponse response = service.listarPorPagina(1);

        // validações
        assertEquals(1, response.page());
        assertEquals(2, response.results().size());

        PersonagemResponse primeiro = response.results().get(0);
        assertEquals(1, primeiro.id());
        assertEquals("Rick Sanchez", primeiro.nome());

        // garante que chamou o client só uma vez
        verify(client, times(1)).buscarPersonagensPorPagina(1);
    }
}
