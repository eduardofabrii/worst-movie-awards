package com.outsera.goldenraspberry.controller;

import com.outsera.goldenraspberry.dto.MovieResponse;
import com.outsera.goldenraspberry.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
@Tag(name = "Filmes", description = "Consulta de indicados e vencedores")
public class MovieController {

    private final MovieService movieService;

    @Operation(summary = "Listar todos os filmes", description = "Retorna os indicados e vencedores da categoria Pior Filme")
    @GetMapping
    public List<MovieResponse> findAll() {
        return movieService.findAll();
    }
}
