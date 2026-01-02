package com.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.student.dto.StudentDTO;
import com.student.service.StudentServeice;

import jakarta.validation.Valid;

@RestController
public class StudentController {
	@Autowired
	StudentServeice service;
	
	@PostMapping("/registration")
	public ResponseEntity<String> studentRegistration(@RequestBody @Valid StudentDTO dto)
	{
		return service.studentRegistration(dto);
		
	}
	
	@GetMapping("/getallstudents")
	public ResponseEntity getAllStudents()
	{
		return service.getallStudents();
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteByusingId(@PathVariable int id)
	{
		return service.deleteStudentByUsingId(id);
	}
	
	@PutMapping("/updatestudentdetails/{id}")
	public ResponseEntity<String> updateStudentDetails(@RequestBody StudentDTO dto, @PathVariable int id)
	{
		return service.updateStudentDetails(id,dto);
	}
	
	

}
