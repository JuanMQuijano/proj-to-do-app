package com.jmquijano.to_do_app.application.impl;

import com.jmquijano.to_do_app.application.GetTaskUseCase;
import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.repository.GetTaskRepository;
import com.jmquijano.to_do_app.infrastructure.controller.dto.output.TaskOutputDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class GetTaskUseCaseImpl implements GetTaskUseCase {

    private final GetTaskRepository getTaskRepository;

    @Override
    public TaskOutputDto getTask(Long id) {
        return TaskMapper.entityToDto(getTaskRepository.getTask(id));
    }

}
