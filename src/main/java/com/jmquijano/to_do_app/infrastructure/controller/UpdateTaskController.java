package com.jmquijano.to_do_app.infrastructure.controller;

import com.jmquijano.to_do_app.application.CompleteTaskUseCase;
import com.jmquijano.to_do_app.application.UpdateTaskInfoUseCase;
import com.jmquijano.to_do_app.domain.entity.ApiResponseDto;
import com.jmquijano.to_do_app.infrastructure.controller.dto.input.TaskInputDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/task")
@AllArgsConstructor
public class UpdateTaskController {

    private final UpdateTaskInfoUseCase updateTaskInfoUseCase;
    private final CompleteTaskUseCase completeTaskUseCase;

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto> updateTaskInfo(@PathVariable Long id, @Valid @RequestBody TaskInputDto taskInputDto) {
        return new ResponseEntity<>(new ApiResponseDto(HttpStatus.OK, HttpStatus.OK.value(), "Task Updated Successfully", updateTaskInfoUseCase.updateTaskInfo(id, taskInputDto)), HttpStatus.OK);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<ApiResponseDto> completeTask(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiResponseDto(HttpStatus.OK, HttpStatus.OK.value(), "Task Completed Successfully", completeTaskUseCase.completeTask(id)), HttpStatus.OK);
    }
}

