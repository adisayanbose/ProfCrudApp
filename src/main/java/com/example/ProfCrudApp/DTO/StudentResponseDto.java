package com.example.ProfCrudApp.DTO;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class StudentResponseDto {

    private Long id;

    private Integer age;

    private String email;

    private String name;

    private Integer roll_no;

    private String subject;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
