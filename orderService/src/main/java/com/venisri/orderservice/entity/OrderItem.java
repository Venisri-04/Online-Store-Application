package com.venisri.orderservice.entity;

import java.sql.Types;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity(name="order_items")
public class OrderItem {
	@Id
	@Column(columnDefinition = "VARCHAR(36)")
	@JdbcTypeCode(Types.VARCHAR)
	private UUID id;
	@Column(name="product_id",columnDefinition = "VARCHAR(36)")
	@JdbcTypeCode(Types.VARCHAR)
	private UUID productId;
  @JoinColumn(name="order_id")
	@ManyToOne(fetch=FetchType.LAZY)
  private Order order;
  @Column(name="product_name")
  private String productName;
  @Column(name="product_description")
  private String productDescription;
  @Column(name="product_details")
  private String productDetails;
  @Column(name="unit_price")
  private double unitPrice;
  private int quantity;
  
}
