package com.example.ProfCrudApp.Controller;

import com.example.ProfCrudApp.DTO.CreateStudentRequestDto;
import com.example.ProfCrudApp.Entity.Student;
import com.example.ProfCrudApp.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    StudentService studentService;

    StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping()
    public ResponseEntity<List<Student>> getStudents(){
        List<Student> students = studentService.readStudents();
        if(students.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(studentService.readStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@RequestParam Long id){
        Student student = studentService.readStudentById(id);
        if(student==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(student);
    }

    @PostMapping
    public ResponseEntity<Student> postStudent(@Valid @RequestBody CreateStudentRequestDto studentRequestDto){
        Student createdStudent = studentService.createStudent(studentRequestDto);
        if(createdStudent == null){
            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(null);
        }
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createdStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> PutStudent(@RequestBody Student student, @RequestParam Long id){
        Student updatedStudent = studentService.updateStudent(student,id);
        if(updatedStudent == null) {
            return ResponseEntity.
                    status(HttpStatus.NOT_MODIFIED).
                    body(null);
        }
        return ResponseEntity.
                ok(updatedStudent);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Student> deleteStudent(@RequestParam Long id){
        boolean deleted= studentService.deleteStudent(id);
        if(!deleted){
            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(null);
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }


}
