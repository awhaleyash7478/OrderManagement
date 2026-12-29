package com.ecommerce.orderManagementSystem.dto;

import com.ecommerce.orderManagementSystem.entity.OrderHistory;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data

public class OwnerViewOrderHistory {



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

    private String cusName;
    private String cusEmail;
    private String cusMobNo;


}
