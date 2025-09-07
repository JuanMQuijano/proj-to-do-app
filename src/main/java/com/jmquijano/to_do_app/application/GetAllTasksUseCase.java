package com.jmquijano.to_do_app.application;

import com.jmquijano.to_do_app.infrastructure.controller.dto.output.TaskOutputDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

public interface GetAllTasksUseCase {

    Page<TaskOutputDto> getAllTasks(PageRequest pageRequest);

}
