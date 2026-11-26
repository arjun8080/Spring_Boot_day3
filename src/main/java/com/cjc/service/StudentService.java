package com.cjc.service;

import java.util.List;

import com.cjc.model.Student;

public interface StudentService {

	public void saveData(Student s);
	
	public List<Student> getAllData();
	
}
