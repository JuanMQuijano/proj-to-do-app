package com.jmquijano.to_do_app.infrastructure.repository.impl;

import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.entity.Task;
import com.jmquijano.to_do_app.domain.exception.NotFoundException;
import com.jmquijano.to_do_app.domain.repository.GetTaskRepository;
import com.jmquijano.to_do_app.infrastructure.repository.TaskRepositoryJpa;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class GetTaskRepositoryImpl implements GetTaskRepository {

    private final TaskRepositoryJpa taskRepository;

    @Override
    public Task getTask(Long id) {
        return taskRepository.findById(id).map(TaskMapper::jpaToEntity).orElseThrow(() -> new NotFoundException("Task Not Found With ID: " + id));
    }

}
