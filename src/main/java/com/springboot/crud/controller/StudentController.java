package com.springboot.crud.controller;

import com.springboot.crud.entity.Student;
import com.springboot.crud.response.StudentResponse;
import com.springboot.crud.service.StudentService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }

    @GetMapping("/students/{studentId}")
    public Student getStudentById(@PathVariable Integer studentId){
        return studentService.getStudent(studentId);
    }

    @DeleteMapping("/students/{studentId}")
    public ResponseEntity<StudentResponse> deleteStudentById(@PathVariable Integer studentId){
        studentService.deleteStudent(studentId);
        int status = HttpStatus.OK.value();
        String message = "Student deleted";
        StudentResponse studentErrorResponse = new StudentResponse(status,message);
        return new ResponseEntity<>(studentErrorResponse,HttpStatus.OK);
    }

    @GetMapping("/students")
    public List<Student> getStudents(){
        return studentService.getStudents();
    }

    @PutMapping("/students")
    public Student updateStudent(@RequestBody Student student){
        return studentService.updateStudent(student);
    }

    @ExceptionHandler
    public ResponseEntity<StudentResponse> handleException(EntityNotFoundException exception){
        int status = HttpStatus.NOT_FOUND.value();
        String message = "Student Not Found";

        StudentResponse studentErrorResponse = new StudentResponse(status,message);
        return new ResponseEntity<>(studentErrorResponse,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<StudentResponse> handleException(MethodArgumentTypeMismatchException exception){
        int status = HttpStatus.BAD_REQUEST.value();

        StudentResponse studentErrorResponse = new StudentResponse(status, exception.getMessage());
        return new ResponseEntity<>(studentErrorResponse,HttpStatus.NOT_FOUND);
    }


}
