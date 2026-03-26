package org.spring.tdprog3.validator;

import org.spring.tdprog3.entity.StudentEntity;
import org.spring.tdprog3.exception.BadRequestCustomException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentValidator {
    public void isValid(StudentEntity s){
        if(s.getReference() == null || s.getReference().trim().isEmpty()){
            throw new BadRequestCustomException("Reference is null or empty for student");
        }
        if(s.getFirstName() == null || s.getFirstName().trim().isEmpty()) {
            throw new BadRequestCustomException("First Name is required for reference " + s.getReference());
        }
        if(s.getLastName() == null || s.getLastName().trim().isEmpty()) {
            throw new BadRequestCustomException("Last Name is required for reference " + s.getReference());
        }
        if(s.getAge() < 0) {
            throw new BadRequestCustomException("Age must be non-negative for reference " +s.getReference() );
        }

    }
    public void validAll(List<StudentEntity> list){
        for(StudentEntity s : list) {
            isValid(s);
        }
    }
}
