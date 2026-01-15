package com.venisri.userService.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.venisri.userService.entity.Location;
import com.venisri.userService.entity.User;
import com.venisri.userService.exceptions.UserNotFoundException;
import com.venisri.userService.records.UserLocationDetailRecord;
import com.venisri.userService.repository.LocationRepository;
import com.venisri.userService.repository.UserRepository;
import com.venisri.userService.response.UserResponse;

@Service
public class UserService {
  private UserRepository userRepository;
  private LocationRepository locationRepository;
  private ModelMapper modelMapper;

  @Autowired
  public UserService(UserRepository userRepository,ModelMapper modelMapper,LocationRepository locationRepository)
  {
	  this.userRepository=userRepository;
	  this.modelMapper=modelMapper;
	  this.locationRepository=locationRepository;
	  
  }
  
  public List<UserResponse> getAllUsers()
  {
	 List<User> users=userRepository.findAll();
	 List<UserResponse> userResponses=new ArrayList<>();
	 for(User user:users)
	 {
		 Location location =locationRepository.findById(user.getLocation().getId()).get();
		 UserResponse userResponse =modelMapper.map(user,UserResponse.class);
		 userResponse.setCity(location.getCity());
	  userResponses.add(userResponse);
	 }
	 return userResponses;
  }
  public UserResponse getUserById(UUID id)
  {
	Optional<User> userOptional=  userRepository.findById(id);
	User user= userOptional.orElseThrow(()->new UserNotFoundException(id));
	Location location =locationRepository.findById(user.getLocation().getId()).get();
	UserResponse userResponse=modelMapper.map(user, UserResponse.class);
	userResponse.setCity(location.getCity());
	return userResponse;
  }
 public UserLocationDetailRecord getUserLocation(UUID userId)
  {
	return  userRepository.findUserLocation(userId); 
  }
}
