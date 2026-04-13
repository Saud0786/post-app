package com.codingshuttle.production_ready_features.advice;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ApiError {
    @JsonFormat(pattern = "hh:mm:ss dd-MM-yyyy")
    private LocalDateTime localDateTime;
    private String error;
    private HttpStatus statusCode;

    public ApiError(){
        this.localDateTime = LocalDateTime.now();
    }

    public ApiError(String error,HttpStatus statusCode){
        this();
        this.error = error;
        this.statusCode = statusCode;
    }

}
