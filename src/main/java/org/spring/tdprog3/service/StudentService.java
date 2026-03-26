package org.spring.tdprog3.service;

import org.spring.tdprog3.entity.StudentEntity;
import org.spring.tdprog3.exception.BadRequestCustomException;
import org.spring.tdprog3.validator.StudentValidator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private List<StudentEntity> students = new ArrayList<>();
    private final StudentValidator studentValidator;
    public StudentService(StudentValidator validator) {
        this.studentValidator = validator;
    }

    public List<StudentEntity> addStudents(List<StudentEntity> students) {
        try{
            studentValidator.validAll(students);
            this.students.addAll(students);
            return this.students;
        } catch (BadRequestCustomException e) {
            throw new BadRequestCustomException(e.getMessage());
        }
        catch (RuntimeException e) {
            throw new RuntimeException("Error adding students" + e.getMessage());
        }

    }

    public List<StudentEntity> getStudents() {
        return students;
    }
}
