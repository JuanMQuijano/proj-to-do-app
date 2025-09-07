package com.jmquijano.to_do_app.application;

import com.jmquijano.to_do_app.infrastructure.controller.dto.output.TaskOutputDto;

public interface CompleteTaskUseCase {
    TaskOutputDto completeTask(Long id);
}
