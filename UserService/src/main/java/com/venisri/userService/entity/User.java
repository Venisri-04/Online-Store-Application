package com.venisri.userService.entity;

import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

@Entity
@Table(name="users")
public class User {
	@Id
	 @Column(name = "id", columnDefinition = "VARCHAR(36)")
	@JdbcTypeCode(Types.VARCHAR)
  private UUID id;
  private String name;
  @Column(name= "mobile_number")
  private String mobileNumber;
  @Column(name= "email_address")
  private String emailAddress;
  private String password;
  @Column(name= "date_of_birth")
  private LocalDate dateOfBirth;
  @Column(name= "last_logged_on")
  private LocalDateTime lastLoggedOn;
  @Column(name= "created_on")
  private LocalDateTime createdOn;
  @Column(name= "updated_on")
  private LocalDateTime updatedOn;
  private String address;
  @ManyToOne
  @JoinColumn(name="cityId")
  private Location location;
}
