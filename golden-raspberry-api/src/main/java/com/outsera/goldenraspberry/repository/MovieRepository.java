package com.outsera.goldenraspberry.repository;

import com.outsera.goldenraspberry.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
