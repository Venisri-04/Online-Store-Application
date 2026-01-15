package com.venisri.userService.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.venisri.userService.entity.Location;
import com.venisri.userService.entity.User;
import com.venisri.userService.records.UserLocationDetailRecord;

public interface UserRepository extends JpaRepository<User,UUID>{
   @Query("select new com.venisri.userService.records.UserLocationDetailRecord(u.location.xCoordinate,u.location.yCoordinate) from User u where u.id=:userId")
   public UserLocationDetailRecord findUserLocation(@Param(value="userId") UUID userId);
}
