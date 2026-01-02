package com.student.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.student.entity.StudentDetails;
import com.student.repository.StudentRepository;

@Repository
public class StudentDAO {
	
	@Autowired
	StudentRepository repository;
	
	
	public StudentDetails studentRegistration(StudentDetails studentDetails)
	{
		return repository.save(studentDetails);
	}


	public List<StudentDetails> getallStudentDetails() {
		
		return repository.findAll();
	}


	public boolean deleteByUsingId(int id) {
		if(!repository.existsById(id))
		{
			return false;
		}
		else
		{
			repository.deleteById(id);
			return true;
		}
			
		
	}

}
