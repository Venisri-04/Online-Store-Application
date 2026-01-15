package com.venisri.inventoryserviceread.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Data
@AllArgsConstructor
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
