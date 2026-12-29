package com.ecommerce.orderManagementSystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.util.List;

@Entity
public class OrderHistory {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private  Long orderId;
    @NotBlank(message = "Order cannot be blank")
    private LocalDate orderDate;
    @NotBlank(message = "Product name cannot be blank")
     private String productName;
    @Positive(message = "Invalid Payment")
private Double totalAmount;

public enum OrderStatus
{
    PENDING, CONFIRMED, PROCESSING, SHIPPED, DELIVERED,CANCELLED
}
@Enumerated(EnumType.STRING)
private OrderStatus orderStatus;

@NotBlank(message = "Delivery address cannot be blank")
private  String deliveryAddress;

public enum PaymentStatus
{
    PENDING,DONE
}
@Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

@ManyToOne
@JoinColumn(name = "cus_id")
   private CustomerInfo customerInfo;
}


