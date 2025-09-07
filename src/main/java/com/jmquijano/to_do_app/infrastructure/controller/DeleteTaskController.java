package com.jmquijano.to_do_app.infrastructure.controller;

import com.jmquijano.to_do_app.application.DeleteTaskUseCase;
import com.jmquijano.to_do_app.domain.entity.ApiResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/task")
@AllArgsConstructor
public class DeleteTaskController {

    private final DeleteTaskUseCase deleteTaskUseCase;

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto> deleteTask(@PathVariable Long id) {
        deleteTaskUseCase.deleteTask(id);
        return new ResponseEntity<>(new ApiResponseDto(HttpStatus.OK, HttpStatus.OK.value(), "Task Deleted Successfully", null), HttpStatus.OK);
    }

}
