package com.jmquijano.to_do_app.domain.repository;

import com.jmquijano.to_do_app.domain.entity.Task;

public interface CreateTaskRepository {

    void createTask(Task task);

}
