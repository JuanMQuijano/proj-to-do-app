package com.jmquijano.to_do_app.infrastructure.repository.impl;

import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.entity.Task;
import com.jmquijano.to_do_app.domain.exception.NotFoundException;
import com.jmquijano.to_do_app.domain.repository.CompleteTaskRepository;
import com.jmquijano.to_do_app.infrastructure.repository.TaskRepositoryJpa;
import com.jmquijano.to_do_app.infrastructure.repository.jpa.TaskJpa;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class CompleteTaskRepositoryImpl implements CompleteTaskRepository {

    private final TaskRepositoryJpa taskRepository;

    @Override
    public Task completeTask(Long id) {
        TaskJpa taskJpa = taskRepository.findById(id).orElseThrow(() -> new NotFoundException("Task Not Found With ID: " + id));
        taskJpa.setCompleted(Boolean.TRUE);
        taskRepository.save(taskJpa);
        return TaskMapper.jpaToEntity(taskJpa);
    }
}
