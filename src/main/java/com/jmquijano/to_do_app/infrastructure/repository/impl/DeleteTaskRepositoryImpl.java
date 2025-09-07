package com.jmquijano.to_do_app.infrastructure.repository.impl;

import com.jmquijano.to_do_app.domain.exception.NotFoundException;
import com.jmquijano.to_do_app.domain.repository.DeleteTaskRepository;
import com.jmquijano.to_do_app.infrastructure.repository.TaskRepositoryJpa;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class DeleteTaskRepositoryImpl implements DeleteTaskRepository {

    private final TaskRepositoryJpa taskRepository;

    @Override
    public void deleteTask(Long id) {
        taskRepository.findById(id).ifPresentOrElse(taskRepository::delete, () -> {
            throw new NotFoundException("Task Not Found With ID: " + id);
        });
    }

}
