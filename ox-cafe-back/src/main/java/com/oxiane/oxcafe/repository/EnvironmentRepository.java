package com.oxiane.oxcafe.repository;

import com.oxiane.oxcafe.model.Environment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnvironmentRepository extends JpaRepository<Environment, Long> {
}
