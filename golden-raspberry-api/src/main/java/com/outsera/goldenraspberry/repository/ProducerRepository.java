package com.outsera.goldenraspberry.repository;

import com.outsera.goldenraspberry.dto.ProducerWinnerResponse;
import com.outsera.goldenraspberry.entity.Producer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProducerRepository extends JpaRepository<Producer, Long> {
    Producer findByNameIgnoreCase(String name);

    @Query("select p.name, m.releaseYear from Movie m join m.producers p where m.winner = true order by p.name, m.releaseYear")
    List<ProducerWinnerResponse> findWins();
}
