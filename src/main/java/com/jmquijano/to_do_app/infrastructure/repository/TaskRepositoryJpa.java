package com.jmquijano.to_do_app.infrastructure.repository;

import com.jmquijano.to_do_app.infrastructure.repository.jpa.TaskJpa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepositoryJpa extends JpaRepository<TaskJpa, Long> {
}
