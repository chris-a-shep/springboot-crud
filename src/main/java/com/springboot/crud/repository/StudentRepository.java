package com.springboot.crud.repository;

import com.springboot.crud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    Student findByFirstNameAndLastName(String firstName, String lastName);
}
