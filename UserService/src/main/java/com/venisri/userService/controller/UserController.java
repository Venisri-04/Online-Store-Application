package com.venisri.userService.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.venisri.userService.entity.Location;
import com.venisri.userService.records.UserLocationDetailRecord;
import com.venisri.userService.response.UserResponse;
import com.venisri.userService.service.UserService;

@Controller
public class UserController {
 private UserService userService;
 @Autowired
 public UserController(UserService userService)
 {
	 this.userService=userService;
 }
 @GetMapping("/users")
 public ResponseEntity<List<UserResponse>> getAllUsers()
 {
	List<UserResponse> userResponses= userService.getAllUsers();
	return ResponseEntity.ok().body(userResponses);
 }
 @GetMapping("/users/{id}")
 public ResponseEntity<UserResponse> getAllUsers(@PathVariable(name="id") UUID id)
 {
	UserResponse userResponse= userService.getUserById(id);
	return ResponseEntity.ok().body(userResponse);
 }
 @GetMapping("/users/{id}/location")
public ResponseEntity<UserLocationDetailRecord> getUserLocation(@PathVariable(name="id") UUID id)
 {
	return ResponseEntity.ok(userService.getUserLocation(id));
 }
}
