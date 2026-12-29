package com.ecommerce.orderManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor


public class CustomerResponse {
    private String phoneNo;
    private String cusName;
    private  Long customerID;
    private String email;

    private String description;
}
