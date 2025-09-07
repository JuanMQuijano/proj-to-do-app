package com.jmquijano.to_do_app.application;

import com.jmquijano.to_do_app.infrastructure.controller.dto.input.TaskInputDto;

public interface CreateTaskUseCase {

    void createTask(TaskInputDto task);

}
