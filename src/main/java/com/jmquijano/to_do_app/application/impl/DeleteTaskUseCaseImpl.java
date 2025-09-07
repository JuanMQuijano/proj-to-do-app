package com.jmquijano.to_do_app.application.impl;

import com.jmquijano.to_do_app.application.DeleteTaskUseCase;
import com.jmquijano.to_do_app.domain.repository.DeleteTaskRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteTaskUseCaseImpl implements DeleteTaskUseCase {

    private final DeleteTaskRepository deleteTaskRepository;

    @Override
    public void deleteTask(Long id) {
        deleteTaskRepository.deleteTask(id);
    }
}
