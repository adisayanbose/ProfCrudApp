package com.example.ProfCrudApp.Controller;

import com.example.ProfCrudApp.Entity.Student;
import com.example.ProfCrudApp.Service.StudentService;
import lombok.extern.java.Log;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/api/student")
public class StudentController {

    StudentService studentService;

    StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping()
    public List<Student> getStudents(){
        return studentService.readStudents();
    }
    @GetMapping("/{id}")
    public Student getStudent(@RequestParam Long id){
        return studentService.readStudentById(id);
    }
    @PostMapping
    public Student postStudent(@RequestBody Student student){
        return studentService.createStudent(student);
    }

    @PutMapping("/${id}")
    public Student PutStudent(@RequestBody Student student, @RequestParam Long id){
        return studentService.updateStudent(student,id);

    }

    @DeleteMapping("/${id}")
    public void deleteStudent(@RequestParam Long id){
         studentService.deleteStudent(id);
    }


}
