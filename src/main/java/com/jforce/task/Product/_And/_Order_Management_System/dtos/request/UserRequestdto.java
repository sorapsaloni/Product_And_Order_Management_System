package com.jforce.task.Product._And._Order_Management_System.dtos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestdto {
	
	@NotBlank
	private String fullName; 

	@NotBlank
	@Email
	private String email; 
	
	@NotBlank
	private String password; 

	@NotBlank
    private String role;
}
