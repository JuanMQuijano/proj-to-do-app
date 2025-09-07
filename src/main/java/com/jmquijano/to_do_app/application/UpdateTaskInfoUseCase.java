package com.jmquijano.to_do_app.application;

import com.jmquijano.to_do_app.infrastructure.controller.dto.input.TaskInputDto;
import com.jmquijano.to_do_app.infrastructure.controller.dto.output.TaskOutputDto;

public interface UpdateTaskInfoUseCase {

    TaskOutputDto updateTaskInfo(Long id, TaskInputDto taskInputDto);

}
