package com.cjc.repository;

import org.springframework.data.repository.CrudRepository;
import com.cjc.model.Student;

public interface StudentRepository extends CrudRepository<Student, Integer> {

}