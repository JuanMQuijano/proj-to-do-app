package com.jmquijano.to_do_app.infrastructure.controller;

import com.jmquijano.to_do_app.application.GetAllTasksUseCase;
import com.jmquijano.to_do_app.application.GetTaskUseCase;
import com.jmquijano.to_do_app.domain.entity.ApiResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/task")
@AllArgsConstructor
public class GetTaskController {

    private final GetAllTasksUseCase getAllTasksUseCase;
    private final GetTaskUseCase getTaskUseCase;

    @GetMapping
    public ResponseEntity<ApiResponseDto> getAllTasks(
            @RequestParam(required = false, defaultValue = "0", name = "page") Integer pageNumber,
            @RequestParam(required = false, defaultValue = "10", name = "size") Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        return new ResponseEntity<>(new ApiResponseDto(HttpStatus.OK, HttpStatus.OK.value(), "All Tasks", getAllTasksUseCase.getAllTasks(pageRequest)), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto> getTaskById(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiResponseDto(HttpStatus.OK, HttpStatus.OK.value(), "Task Found", getTaskUseCase.getTask(id)),  HttpStatus.OK);
    }

}
