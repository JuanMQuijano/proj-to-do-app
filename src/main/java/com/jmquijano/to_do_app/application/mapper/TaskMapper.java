package com.jmquijano.to_do_app.application.mapper;

import com.jmquijano.to_do_app.domain.entity.Task;
import com.jmquijano.to_do_app.infrastructure.controller.dto.input.TaskInputDto;
import com.jmquijano.to_do_app.infrastructure.controller.dto.output.TaskOutputDto;
import com.jmquijano.to_do_app.infrastructure.repository.jpa.TaskJpa;
import org.springframework.data.domain.Page;

public abstract class TaskMapper {

    public static Task dtoToEntity(TaskInputDto entity) {
        if (entity == null) return null;

        return Task.builder()
                .title(entity.getTitle())
                .description(entity.getDescription())
                .build();
    }

    public static TaskJpa entityToJpa(Task entity) {
        if (entity == null) return null;

        return TaskJpa.builder()
                .title(entity.getTitle())
                .description(entity.getDescription())
                .completed(Boolean.FALSE)
                .build();
    }

    public static Task jpaToEntity(TaskJpa entity) {
        if (entity == null) return null;

        return new Task(entity.getId(), entity.getTitle(), entity.getDescription(), entity.getCompleted(), entity.getCreatedAt(), entity.getUpdatedAt());
    }

    public static Page<Task> jpaToEntityList(Page<TaskJpa> entity) {
        if (entity == null) return null;

        return entity.map(TaskMapper::jpaToEntity);
    }

    public static TaskOutputDto entityToDto(Task entity) {
        if (entity == null) return null;

        return new TaskOutputDto(entity.getId(), entity.getTitle(), entity.getDescription(), entity.getCompleted());
    }

    public static Page<TaskOutputDto> entityToDtoList(Page<Task> entity) {
        if (entity == null) return null;
        return entity.map(TaskMapper::entityToDto);
    }

}
