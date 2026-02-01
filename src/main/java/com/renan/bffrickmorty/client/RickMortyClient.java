package com.renan.bffrickmorty.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RickMortyClient {

    private final RestClient restClient;

    public RickMortyClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://rickandmortyapi.com/api")
                .build();
    }

    public RickMortyCharactersResponse buscarPersonagensPorPagina(int page) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/character")
                        .queryParam("page", page)
                        .build())
                .retrieve()
                .body(RickMortyCharactersResponse.class);
    }

    // 🔹 ESTE MÉTODO É O QUE FALTAVA
    public RickMortyCharactersResponse buscarPorNome(String nome) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/character")
                        .queryParam("name", nome)
                        .build())
                .retrieve()
                .body(RickMortyCharactersResponse.class);
    }
}
