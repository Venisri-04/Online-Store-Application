package com.venisri.userService.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Data;
import lombok.NoArgsConstructor;

 @Data
 @NoArgsConstructor
public class UserResponse {
	  private UUID id;
	  private String name;
	  private String mobileNumber;
	  private String emailAddress;
	  private String password;
	  private LocalDate dateOfBirth;
	  private LocalDateTime lastLoggedOn;
	  private String address;
	  private String city;
	  private LocalDateTime createdOn;
	  private LocalDateTime updatedOn;
}
