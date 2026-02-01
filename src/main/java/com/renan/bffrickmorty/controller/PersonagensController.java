package com.renan.bffrickmorty.controller;

import com.renan.bffrickmorty.dto.PersonagemResponse;
import com.renan.bffrickmorty.dto.PersonagensPageResponse;
import com.renan.bffrickmorty.service.PersonagensService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/personagens")
public class PersonagensController {

    private final PersonagensService service;

    public PersonagensController(PersonagensService service) {
        this.service = service;
    }

    @GetMapping
    public PersonagensPageResponse listar(@RequestParam int page) {
        return service.listarPorPagina(page);
    }

    @GetMapping("/{nome}")
    public PersonagemResponse buscar(@PathVariable String nome) {
        return service.buscarPorNome(nome);
    }
}
