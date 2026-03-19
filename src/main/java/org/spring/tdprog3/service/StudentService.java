package org.spring.tdprog3.service;

import org.spring.tdprog3.entity.StudentEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private List<StudentEntity> students = new ArrayList<>();

    public List<StudentEntity> addStudents(List<StudentEntity> students) {
        try{
            this.students.addAll(students);
            return this.students;
        }catch (RuntimeException e) {
            throw new RuntimeException("Error adding students", e);
        }

    }

    public List<StudentEntity> getStudents() {
        return students;
    }
}
