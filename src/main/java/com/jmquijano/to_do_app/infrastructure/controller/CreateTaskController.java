package com.jmquijano.to_do_app.infrastructure.controller;

import com.jmquijano.to_do_app.application.CreateTaskUseCase;
import com.jmquijano.to_do_app.domain.entity.ApiResponseDto;
import com.jmquijano.to_do_app.domain.exception.MissingFieldException;
import com.jmquijano.to_do_app.infrastructure.controller.dto.input.TaskInputDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/task")
@AllArgsConstructor
public class CreateTaskController {

    private final CreateTaskUseCase createTaskUseCase;

    @PostMapping
    public ResponseEntity<ApiResponseDto> createTask(@Valid @RequestBody TaskInputDto task, Errors errors) {

        if (errors.hasErrors()) {
            String msgError = errors.getFieldError().getDefaultMessage();
            throw new MissingFieldException(msgError);
        }

        createTaskUseCase.createTask(task);
        return new ResponseEntity<>(new ApiResponseDto(HttpStatus.CREATED, HttpStatus.CREATED.value(), "Task Created Successfully", task), HttpStatus.CREATED);
    }

}
