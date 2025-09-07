package com.jmquijano.to_do_app.application.impl;

import com.jmquijano.to_do_app.application.CreateTaskUseCase;
import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.repository.CreateTaskRepository;
import com.jmquijano.to_do_app.infrastructure.controller.dto.input.TaskInputDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateTaskUseCaseImpl implements CreateTaskUseCase {

    private final CreateTaskRepository createTaskRepository;

    @Override
    public void createTask(TaskInputDto task) {
        createTaskRepository.createTask(TaskMapper.dtoToEntity(task));
    }
}
