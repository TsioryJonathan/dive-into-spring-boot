package org.spring.tdprog3.controller;

import org.spring.tdprog3.entity.StudentEntity;
import org.spring.tdprog3.exception.BadRequestCustomException;
import org.spring.tdprog3.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @PostMapping("/students")
    public ResponseEntity<?> addStudents(@RequestBody List<StudentEntity> students) {
        try{
            List<StudentEntity> studs = studentService.addStudents(students);
            return ResponseEntity.status(HttpStatus.CREATED).body(studs);
        } catch (BadRequestCustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }

    @GetMapping("/students")
    public ResponseEntity<List<StudentEntity>> getStudents(@RequestHeader("Accept") String accept) {
        if(accept == null || accept.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        else if(!accept.contains("application/json")) {
            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
        }
        else{
            List<StudentEntity> studs = studentService.getStudents();
            return ResponseEntity.status(HttpStatus.OK).body(studs);
        }
    }
}
