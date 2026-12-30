package com.outsera.goldenraspberry.controller;

import com.outsera.goldenraspberry.dto.AwardIntervalResponse;
import com.outsera.goldenraspberry.service.ProducerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/producers")
@RequiredArgsConstructor
@Tag(name = "Produtores", description = "Consulta de produtores")
public class ProducerController {

    private final ProducerService producerService;

    @Operation(summary = "Listar os menores e maiores intervalos entre prêmios", description = "Retorna os produtores com o menor e o maior intervalo entre duas vitórias consecutivas. Em caso de empate, retorna todos")
    @GetMapping("/awards-intervals")
    public AwardIntervalResponse findAwardIntervals() {
        return producerService.findAwardIntervals();
    }
}
