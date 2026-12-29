package com.outsera.goldenraspberry.service;

import com.outsera.goldenraspberry.dto.MovieResponse;
import com.outsera.goldenraspberry.entity.Producer;
import com.outsera.goldenraspberry.entity.Studio;
import com.outsera.goldenraspberry.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    public List<MovieResponse> findAll() {
        return movieRepository
                .findAllWithProducersAndStudios()
                .stream()
                .map(movie -> new MovieResponse(
                        movie.getTitle(),
                        movie.getReleaseYear(),
                        movie.getStudios().stream().map(Studio::getName).toList(),
                        movie.getProducers().stream().map(Producer::getName).toList(),
                        movie.isWinner()))
                .toList();
    }
}
