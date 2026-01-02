package com.student.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int studentId;
	
	@Column(nullable = false,length = 50)
	private String studentName;
	@Column(nullable = false,length = 50, unique = true)
	private String emailId;
	@Column(nullable = false,length = 12, unique = true)
	 private long mobileNumber;
	@Column(nullable = false)
	 private int age;
	@Column(nullable = false)
	 private String gender;
	
	
	

}
