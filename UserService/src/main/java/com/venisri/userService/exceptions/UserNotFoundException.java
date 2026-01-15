package com.venisri.userService.exceptions;

import java.util.UUID;

public class UserNotFoundException extends RuntimeException{
   public UserNotFoundException(UUID userId)
   {
	   super("User with iserId: "+userId+" not found Exception");
   }
}
