package com.jmquijano.to_do_app.infrastructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskOutputDto {

    private Long id;
    private String title;
    private String description;
    private Boolean completed;

}
