package com.jmquijano.to_do_app.infrastructure.repository.impl;

import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.entity.Task;
import com.jmquijano.to_do_app.domain.repository.GetAllTaskRepository;
import com.jmquijano.to_do_app.infrastructure.repository.TaskRepositoryJpa;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@AllArgsConstructor
public class GetAllTaskRepositoryImpl implements GetAllTaskRepository {

    private final TaskRepositoryJpa taskRepositoryJpa;

    @Override
    public Page<Task> getAllTasks(PageRequest pageRequest) {
        return TaskMapper.jpaToEntityList(taskRepositoryJpa.findAll(pageRequest));
    }

}
