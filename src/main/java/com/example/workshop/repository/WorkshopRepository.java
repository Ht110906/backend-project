package com.example.workshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.workshop.model.Workshop;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {
}
