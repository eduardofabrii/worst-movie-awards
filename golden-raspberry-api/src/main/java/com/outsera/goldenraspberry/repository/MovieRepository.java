package com.outsera.goldenraspberry.repository;

import com.outsera.goldenraspberry.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    @Query("select m from Movie m left join fetch m.producers left join fetch m.studios")
    List<Movie> findAllWithProducersAndStudios();
}
