package com.example.ProfCrudApp.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
public class CreateStudentRequestDto {

    @NotNull(message = "age should not be null")
    @Min(value = 18,message = "minimum age requirement no tmet")
    private Integer age;

    @Email
    @NotEmpty
    private String email;

    @NotBlank
    private String name;

    @NotNull(message = "roll_no can not be null")
    private Integer roll_no;

    @NotBlank
    private String subject;

}
