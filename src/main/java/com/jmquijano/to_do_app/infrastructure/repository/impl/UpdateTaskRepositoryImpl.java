package com.jmquijano.to_do_app.infrastructure.repository.impl;

import com.jmquijano.to_do_app.application.mapper.TaskMapper;
import com.jmquijano.to_do_app.domain.entity.Task;
import com.jmquijano.to_do_app.domain.exception.NotFoundException;
import com.jmquijano.to_do_app.domain.repository.UpdateTaskRepository;
import com.jmquijano.to_do_app.infrastructure.repository.TaskRepositoryJpa;
import com.jmquijano.to_do_app.infrastructure.repository.jpa.TaskJpa;
import io.micrometer.common.util.StringUtils;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class UpdateTaskRepositoryImpl implements UpdateTaskRepository {

    private final TaskRepositoryJpa taskRepositoryJpa;

    @Override
    public Task updateTaskInfo(Long id, Task task) {

        TaskJpa taskJpa = taskRepositoryJpa.findById(id).orElseThrow(() -> new NotFoundException("Task Not Found With ID: " + id));

        if (!StringUtils.isEmpty(task.getTitle())) {
            taskJpa.setTitle(task.getTitle());
        }

        if (!StringUtils.isEmpty(task.getDescription())) {
            taskJpa.setDescription(task.getDescription());
        }

        taskRepositoryJpa.save(taskJpa);

        return TaskMapper.jpaToEntity(taskJpa);
    }
}
