package com.example.ProfCrudApp.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Value;
import org.aspectj.bridge.IMessage;

public class UpdateStudentRequestDTO {


    @NotNull
    @Min(value = 18,message = "Minimum age requirement not met")
    private Integer age;

    @NotEmpty(message = "name cant be empty")
    private String name;

    @NotEmpty(message = "subject cant be empty")
    private String subject;

}
