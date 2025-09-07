package com.jmquijano.to_do_app.domain.repository;

import com.jmquijano.to_do_app.domain.entity.Task;

public interface UpdateTaskRepository {

    Task updateTaskInfo(Long id, Task task);

}
