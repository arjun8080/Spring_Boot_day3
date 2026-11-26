package com.cjc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.model.Student;
import com.cjc.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {


	StudentRepository sr;
	
	public StudentServiceImpl(StudentRepository sr) {
		this.sr = sr;
	}
	
	@Override
	public void saveData(Student s) {
		System.out.println("In service : " +s.getName());
		sr.save(s);   //Data pass to Repository -> Insert data into database
	}

	@Override
	public List<Student> getAllData() {
		// TODO Auto-generated method stub
		return null;
	}



	
}
