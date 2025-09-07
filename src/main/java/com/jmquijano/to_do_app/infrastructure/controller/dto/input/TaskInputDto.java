package com.jmquijano.to_do_app.infrastructure.controller.dto.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskInputDto {

    @NotBlank(message = "Task must have a title")
    @Size(min = 5, message = "Task title should have at least 5 characters")
    private String title;

    private String description;

}
