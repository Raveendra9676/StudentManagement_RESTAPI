package com.student.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.student.dto.StudentDTO;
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


	public StudentDetails updateStudentDetals(int id,StudentDetails details) {
		
		Optional<StudentDetails> opt=repository.findById(id);
		if(opt.isPresent())
		{
			StudentDetails student=opt.get();
			
			student.setAge(details.getAge());
			student.setEmailId(details.getEmailId());
			student.setGender(details.getGender());
			student.setMobileNumber(details.getMobileNumber());
			student.setStudentName(details.getStudentName());
			
			return repository.save(student);
			
			
		}
		return null;
		
	}

}
