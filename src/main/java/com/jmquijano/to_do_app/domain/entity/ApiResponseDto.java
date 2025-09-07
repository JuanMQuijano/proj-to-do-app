package com.jmquijano.to_do_app.domain.entity;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

public record ApiResponseDto(
        HttpStatus status,
        Integer statusCode,
        String message,
        Object result
) {

}
