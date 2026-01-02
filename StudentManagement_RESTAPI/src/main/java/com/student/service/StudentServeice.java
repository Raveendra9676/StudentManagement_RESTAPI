package com.student.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.student.config.EmailConfig;
import com.student.dao.StudentDAO;
import com.student.dto.StudentDTO;
import com.student.entity.StudentDetails;
@Service
public class StudentServeice {
	
	@Autowired
	ModelMapper mapper;
	@Autowired
	StudentDAO dao;
	@Autowired
	EmailConfig config;
	public ResponseEntity<String> studentRegistration(StudentDTO studentDTO)
	{
		StudentDetails studentDetails=new StudentDetails();
		
		studentDetails.setAge(studentDTO.getAge());
		studentDetails.setEmailId(studentDTO.getEmailId());
		studentDetails.setGender(studentDTO.getGender());
		studentDetails.setMobileNumber(studentDTO.getMobileNumber());
		studentDetails.setStudentName(studentDTO.getStudentName());
		
		StudentDetails details=dao.studentRegistration(studentDetails);
		
		if(details.getStudentId()>0)
		{
			config.send(details.getEmailId(), details.getStudentName());
			return new ResponseEntity<>("registration sucessful......",HttpStatus.CREATED);
			
			
		}
		
		else
		{
			return new ResponseEntity<String>("details not saved....",HttpStatus.FAILED_DEPENDENCY);
		}
	}
	public ResponseEntity getallStudents() {
		
		 if(dao.getallStudentDetails().isEmpty())
		 {
			 return ResponseEntity
		                .status(HttpStatus.NO_CONTENT)
		                .body("No students exist in the database");
		 }
		 else
		 {
			 return ResponseEntity.status(HttpStatus.FOUND).body(dao.getallStudentDetails());
		 }
		
	}
	public ResponseEntity<String> deleteStudentByUsingId(int id) {
		
		if(dao.deleteByUsingId(id))
		{
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(" student deleted sucessfully");
		}
		else
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("no  id exists in the databse");
		}
		
	}
	public ResponseEntity<String> updateStudentDetails(int id,StudentDTO studentDTO) {
		StudentDetails studentDetails=new StudentDetails();
		
		studentDetails.setAge(studentDTO.getAge());
		studentDetails.setEmailId(studentDTO.getEmailId());
		studentDetails.setGender(studentDTO.getGender());
		studentDetails.setMobileNumber(studentDTO.getMobileNumber());
		studentDetails.setStudentName(studentDTO.getStudentName());
		
		if(dao.updateStudentDetals(id,studentDetails)==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student id is not found in the db");
		}
		else
		{
			return ResponseEntity.status(HttpStatus.OK).body("details updated sucessfully");
			
		}
	}
	
	

}
