package com.jmquijano.to_do_app.application.impl;

import com.jmquijano.to_do_app.application.CompleteTaskUseCase;
import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.repository.CompleteTaskRepository;
import com.jmquijano.to_do_app.infrastructure.controller.dto.output.TaskOutputDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CompleteTaskUseCaseImpl implements CompleteTaskUseCase {

    private final CompleteTaskRepository completeTaskRepository;

    @Override
    public TaskOutputDto completeTask(Long id) {
        return TaskMapper.entityToDto(completeTaskRepository.completeTask(id));
    }
}
