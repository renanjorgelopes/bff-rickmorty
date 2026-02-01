package com.renan.bffrickmorty.dto;

import java.util.List;

public record PersonagensPageResponse(int page, List<PersonagemResponse> results) {}
