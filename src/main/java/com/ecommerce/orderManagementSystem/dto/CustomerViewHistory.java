package com.ecommerce.orderManagementSystem.dto;

import com.ecommerce.orderManagementSystem.entity.CustomerInfo;
import com.ecommerce.orderManagementSystem.entity.OrderHistory;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CustomerViewHistory {


        private  Long orderId;

        private LocalDate orderDate;

        private String productName;

        private Double totalAmount;

        public enum OrderStatus
        {
            PENDING, CONFIRMED, PROCESSING, SHIPPED, DELIVERED,CANCELLED
        }
        @Enumerated(EnumType.STRING)
        private OrderHistory.OrderStatus orderStatus;
 private  String deliveryAddress;

        public enum PaymentStatus
        {
            PENDING,DONE
        }
        @Enumerated(EnumType.STRING)
        private OrderHistory.PaymentStatus paymentStatus;



    }

