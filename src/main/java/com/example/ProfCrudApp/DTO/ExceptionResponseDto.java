package com.example.ProfCrudApp.DTO;

import jdk.jfr.Timestamp;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ExceptionResponseDto {


    private LocalDateTime timestamp;
    private Integer StatusCode;
    private String message;
    private String error;
    private String path;
}
