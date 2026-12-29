package com.outsera.goldenraspberry.repository;

import com.outsera.goldenraspberry.entity.Studio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudioRepository extends JpaRepository<Studio, Long> {
        Studio findByNameIgnoreCase(String name);
}
