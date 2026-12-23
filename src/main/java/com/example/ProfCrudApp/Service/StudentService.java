package com.example.ProfCrudApp.Service;

import com.example.ProfCrudApp.Entity.Student;
import com.example.ProfCrudApp.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> readStudents(){
        return studentRepository.findAll();
    }

    public Student readStudentById(Long id){
        return studentRepository.findById(id).orElse(null);
    }

    public Student createStudent(Student student) {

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
