package com.example.ProfCrudApp.Controller;

import com.example.ProfCrudApp.DTO.CreateStudentRequestDto;
import com.example.ProfCrudApp.DTO.StudentResponseDto;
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
    public ResponseEntity<List<StudentResponseDto>> getStudents(){
        List<StudentResponseDto> students = studentService.readStudents();
        return ResponseEntity.ok(studentService.readStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudent(@PathVariable Long id){
        StudentResponseDto student = studentService.readStudentById(id);
        return ResponseEntity.ok(student);
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> postStudent(@Valid @RequestBody CreateStudentRequestDto studentRequestDto){
        StudentResponseDto createdStudent = studentService.createStudent(studentRequestDto);
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createdStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> PutStudent(@RequestBody Student student, @PathVariable Long id){
        StudentResponseDto updatedStudent = studentService.updateStudent(student,id);
        return ResponseEntity.
                ok(updatedStudent);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        boolean deleted= studentService.deleteStudent(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Student has been deleted");
    }


}
