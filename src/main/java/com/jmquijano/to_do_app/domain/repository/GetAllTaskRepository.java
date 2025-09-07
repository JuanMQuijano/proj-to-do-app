package com.jmquijano.to_do_app.domain.repository;

import com.jmquijano.to_do_app.domain.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

public interface GetAllTaskRepository {

    Page<Task> getAllTasks(PageRequest pageRequest);

}
