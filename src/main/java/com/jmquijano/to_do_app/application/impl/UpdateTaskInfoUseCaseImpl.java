package com.jmquijano.to_do_app.application.impl;

import com.jmquijano.to_do_app.application.UpdateTaskInfoUseCase;
import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.repository.UpdateTaskRepository;
import com.jmquijano.to_do_app.infrastructure.controller.dto.input.TaskInputDto;
import com.jmquijano.to_do_app.infrastructure.controller.dto.output.TaskOutputDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateTaskInfoUseCaseImpl implements UpdateTaskInfoUseCase {

    private final UpdateTaskRepository updateTaskRepository;

    @Override
    public TaskOutputDto updateTaskInfo(Long id, TaskInputDto taskInputDto) {
        return TaskMapper.entityToDto(updateTaskRepository.updateTaskInfo(id, TaskMapper.dtoToEntity(taskInputDto)));
    }
}
