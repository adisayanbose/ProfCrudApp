package com.example.ProfCrudApp.Service;

import com.example.ProfCrudApp.DTO.CreateStudentRequestDto;
import com.example.ProfCrudApp.Entity.Student;
import com.example.ProfCrudApp.Mapper.StudentMapper;
import com.example.ProfCrudApp.Repository.StudentRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class StudentService {

    private final StudentRepository studentRepository;

    private final StudentMapper studentMapper;

    StudentService(StudentRepository studentRepository,StudentMapper studentMapper){
        this.studentMapper= studentMapper;
        this.studentRepository = studentRepository;
    }

    public List<Student> readStudents(){
        return studentRepository.findAll();
    }

    public Student readStudentById(Long id){
        return studentRepository.findById(id).orElse(null);
    }

    public Student createStudent(CreateStudentRequestDto studentRequestDto) {
        Student student = studentMapper.toEntity(studentRequestDto);
        return studentRepository.save(student);
    }

    public Student updateStudent(Student student,long id){
        return studentRepository.save(student);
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
