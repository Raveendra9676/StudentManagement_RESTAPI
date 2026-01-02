package com.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentDTO {
	
	
	@NotBlank(message = "Student name is required")
    private String studentName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String emailId;

    @NotNull(message = "Mobile number is required")
    @Min(6000000000L)
    @Max(9999999999L)
    private long mobileNumber;

    @NotNull(message = "Age is required")
    @Min(1)
    @Max(120)
    private int age;

    @NotBlank(message = "Gender is required")
    private String gender;

}
