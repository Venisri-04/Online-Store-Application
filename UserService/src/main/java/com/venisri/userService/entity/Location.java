package com.venisri.userService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name="locations")
public class Location {
	@Id
 private int id;
 private String city;
 @Column(name="x_coordinate")
 private double xCoordinate;
 @Column(name="y_coordinate")
 private double yCoordinate;
}
