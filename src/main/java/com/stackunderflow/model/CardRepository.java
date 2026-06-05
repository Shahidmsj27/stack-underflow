package com.stackunderflow.model;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CardRepository extends JpaRepository<Card, String> {
    List<Card> findByCategory(String category);
    long countBySeeded(boolean seeded);
}
