package com.example.ProfCrudApp.Service;

import com.example.ProfCrudApp.DTO.CreateStudentRequestDto;
import com.example.ProfCrudApp.DTO.StudentResponseDto;
import com.example.ProfCrudApp.Entity.Student;
import com.example.ProfCrudApp.Mapper.StudentMapper;
import com.example.ProfCrudApp.Repository.StudentRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service

public class StudentService {

    private final StudentRepository studentRepository;

    private final StudentMapper studentMapper;

    StudentService(StudentRepository studentRepository,StudentMapper studentMapper){
        this.studentMapper= studentMapper;
        this.studentRepository = studentRepository;
    }

    public List<StudentResponseDto> readStudents(){
        List<Student> students = studentRepository.findAll();
        return studentMapper.toResponseDto(students);
    }

    public StudentResponseDto readStudentById(Long id){
        Student student= studentRepository.findById(id).orElse(null);
        return studentMapper.toResponseDto(student);
    }

    public StudentResponseDto createStudent(CreateStudentRequestDto studentRequestDto) {
        Student student = studentMapper.toEntity(studentRequestDto);
        Student createdStudent = studentRepository.save(student);
        return studentMapper.toResponseDto(createdStudent);
    }

    public StudentResponseDto updateStudent(@Valid @RequestBody Student student, long id){
        Student updatedStudent =  studentRepository.save(student);
        return  studentMapper.toResponseDto(updatedStudent);
    }

    public boolean deleteStudent(Long id){
         try{
             studentRepository.deleteById(id);
             return true;
         }
         catch (Exception e) {
             return false;
         }
    }

}
