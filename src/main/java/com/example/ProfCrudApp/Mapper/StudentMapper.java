package com.example.ProfCrudApp.Mapper;

import com.example.ProfCrudApp.DTO.CreateStudentRequestDto;
import com.example.ProfCrudApp.DTO.StudentResponseDto;
import com.example.ProfCrudApp.DTO.UpdateStudentRequestDTO;
import com.example.ProfCrudApp.Entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "id" , ignore = true)
    Student toEntity(CreateStudentRequestDto createStudentRequestDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email",ignore = true)
    Student toEntity(UpdateStudentRequestDTO updateStudentRequestDTO);

    StudentResponseDto toResponseDto(Student student);

    List<StudentResponseDto> toResponseDto(List<Student> studentList);

}
