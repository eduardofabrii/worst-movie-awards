package com.outsera.goldenraspberry.repository;

import com.outsera.goldenraspberry.entity.Producer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProducerRepository extends JpaRepository<Producer, Long> {
    Producer findByNameIgnoreCase(String name);
}
