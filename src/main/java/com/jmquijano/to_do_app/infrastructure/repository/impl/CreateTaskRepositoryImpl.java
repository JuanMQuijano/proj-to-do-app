package com.jmquijano.to_do_app.infrastructure.repository.impl;

import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.entity.Task;
import com.jmquijano.to_do_app.domain.repository.CreateTaskRepository;
import com.jmquijano.to_do_app.infrastructure.repository.TaskRepositoryJpa;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class CreateTaskRepositoryImpl implements CreateTaskRepository {

    private final TaskRepositoryJpa taskRepository;

    @Override
    public void createTask(Task task) {
        taskRepository.save(TaskMapper.entityToJpa(task));
    }

}
