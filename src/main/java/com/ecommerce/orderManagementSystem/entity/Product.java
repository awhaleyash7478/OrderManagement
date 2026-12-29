package com.ecommerce.orderManagementSystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productID;
    @NotBlank(message = "Product name cannot be blank")
private String productName;
    @NotBlank(message = "Brand cannot be blank")
 private String brand;
@NotBlank(message = "Category cannot be blank")
private String  categoryID;
@NotBlank(message = "Description cannot be blank")
private String description;
@Positive(message = "Invalid purchase price")
private double purchaseprice;
@Positive(message = "Invalid purchase price")

private  double sellingprice;
public enum ProductStatus
{
    ACTIVE, INACTIVE, DISCONTINUED
}
@Enumerated(EnumType.STRING)
ProductStatus status;
@ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
