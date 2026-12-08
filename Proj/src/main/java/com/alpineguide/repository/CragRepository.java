package com.alpineguide.repository;

import com.alpineguide.model.Crag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CragRepository extends JpaRepository<Crag, Long> {
}