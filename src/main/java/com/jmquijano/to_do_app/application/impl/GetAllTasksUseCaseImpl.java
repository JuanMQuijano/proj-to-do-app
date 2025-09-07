package com.jmquijano.to_do_app.application.impl;

import com.jmquijano.to_do_app.application.GetAllTasksUseCase;
import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.repository.GetAllTaskRepository;
import com.jmquijano.to_do_app.infrastructure.controller.dto.output.TaskOutputDto;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetAllTasksUseCaseImpl implements GetAllTasksUseCase {

    private final GetAllTaskRepository getAllTaskRepository;

    @Override
    public Page<TaskOutputDto> getAllTasks(PageRequest pageRequest) {
        return TaskMapper.entityToDtoList(getAllTaskRepository.getAllTasks(pageRequest));
    }
}
