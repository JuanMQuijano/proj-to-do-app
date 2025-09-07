package com.jmquijano.to_do_app.domain.exception;

import com.jmquijano.to_do_app.domain.entity.ApiResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler({Exception.class, MissingFieldException.class, NotFoundException.class})
    public ResponseEntity<ApiResponseDto> handleException(Exception e) {

        ApiResponseDto apiResponseDto = null;

        if (e instanceof MissingFieldException missingFieldException) {
            apiResponseDto = new ApiResponseDto(HttpStatus.BAD_REQUEST, HttpStatus.BAD_REQUEST.value(), missingFieldException.getMessage(), null);
        } else if (e instanceof NotFoundException notFoundException) {
            apiResponseDto = new ApiResponseDto(HttpStatus.NOT_FOUND, HttpStatus.NOT_FOUND.value(), notFoundException.getMessage(), null);
        } else {
            apiResponseDto = new ApiResponseDto(HttpStatus.INTERNAL_SERVER_ERROR, HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage(), null);
        }

        return new ResponseEntity<>(apiResponseDto, apiResponseDto.status());
    }


}
