package com.outsera.goldenraspberry.service;

import com.outsera.goldenraspberry.dto.AwardIntervalResponse;
import com.outsera.goldenraspberry.dto.ProducerIntervalResponse;
import com.outsera.goldenraspberry.dto.ProducerWinnerResponse;
import com.outsera.goldenraspberry.repository.ProducerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ProducerService {

    private final ProducerRepository producerRepository;

    public AwardIntervalResponse findAwardIntervals() {
        List<ProducerWinnerResponse> wins = producerRepository.findWins();
        List<ProducerIntervalResponse> intervals = new ArrayList<>();
        List<ProducerIntervalResponse> min = new ArrayList<>();
        List<ProducerIntervalResponse> max = new ArrayList<>();

        int menor = Integer.MAX_VALUE;
        int maior = Integer.MIN_VALUE;

        for (int i = 1; i < wins.size(); i++) {
            ProducerWinnerResponse anterior = wins.get(i - 1);
            ProducerWinnerResponse atual = wins.get(i);

            if (anterior.producer().equals(atual.producer())) {
                int distance = atual.yearWin() - anterior.yearWin();
                intervals.add(new ProducerIntervalResponse(
                        atual.producer(), distance, anterior.yearWin(), atual.yearWin()));
            }
        }

        for (ProducerIntervalResponse producerInterval : intervals) {
            if (producerInterval.interval() < menor) { menor = producerInterval.interval(); }
            if (maior < producerInterval.interval()) { maior = producerInterval.interval(); }
        }

        for (ProducerIntervalResponse producerInterval : intervals) {
            if (producerInterval.interval() == menor) { min.add(producerInterval); }
            if (producerInterval.interval() == maior) { max.add(producerInterval); }
        }

        return new AwardIntervalResponse(min, max);
    }
}
