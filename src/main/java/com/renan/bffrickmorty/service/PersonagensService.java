package com.renan.bffrickmorty.service;

import com.renan.bffrickmorty.client.RickMortyClient;
import com.renan.bffrickmorty.dto.PersonagemResponse;
import com.renan.bffrickmorty.dto.PersonagensPageResponse;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class PersonagensService {

    private final RickMortyClient client;

    public PersonagensService(RickMortyClient client) {
        this.client = client;
    }

    @Cacheable(value = "charactersByPage", key = "#page")
    public PersonagensPageResponse listarPorPagina(int page) {
        var apiResponse = client.buscarPersonagensPorPagina(page);

        List<PersonagemResponse> results = apiResponse.results().stream()
                .map(p -> new PersonagemResponse(p.id(), p.name()))
                .toList();

        return new PersonagensPageResponse(page, results);
    }

    @Cacheable(value = "characterByName", key = "#nome.toLowerCase()")
    public PersonagemResponse buscarPorNome(String nome) {
        try {
            var response = client.buscarPorNome(nome);

            if (response == null || response.results() == null || response.results().isEmpty()) {
                throw new ResponseStatusException(NOT_FOUND, "Personagem nao encontrado");
            }

            var first = response.results().get(0);
            return new PersonagemResponse(first.id(), first.name());

        } catch (HttpClientErrorException.NotFound e) {
            // A API do Rick and Morty retorna 404 quando não acha o nome
            throw new ResponseStatusException(NOT_FOUND, "Personagem nao encontrado");
        }
    }
}
