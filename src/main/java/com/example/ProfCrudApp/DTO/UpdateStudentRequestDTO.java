package com.example.ProfCrudApp.DTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class UpdateStudentRequestDTO {


    @NotNull
    private Integer age;

    @NotEmpty
    private String name;

    @NotEmpty
    private String subject;

}
