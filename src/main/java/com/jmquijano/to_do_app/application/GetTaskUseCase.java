package com.jmquijano.to_do_app.application;

import com.jmquijano.to_do_app.infrastructure.controller.dto.output.TaskOutputDto;

public interface GetTaskUseCase {

    TaskOutputDto getTask(Long id);

}
