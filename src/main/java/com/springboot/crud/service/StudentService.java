package com.springboot.crud.service;

import com.springboot.crud.entity.Student;
import com.springboot.crud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student addStudent(Student student){
        studentRepository.save(student);
        return student;
    }

    public Student getStudent(Integer studentId){
        return studentRepository.getReferenceById(studentId);
    }

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public void deleteStudent(Integer studentId){
        Student studentToDelete = getStudent(studentId);
        studentRepository.delete(studentToDelete);
    }

    public Student updateStudent(Student student){
        Student currentStudent = studentRepository.findByFirstNameAndLastName(student.getFirstName(),student.getLastName());
        if(student.getEmail()!=null){
            currentStudent.setEmail(student.getEmail());
        }
        return studentRepository.save(currentStudent);
    }
}
