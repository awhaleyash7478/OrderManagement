package com.ecommerce.orderManagementSystem.dto;

import com.ecommerce.orderManagementSystem.entity.CustomerInfo;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.annotations.CurrentTimestamp;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;


@Data
public class CustomerRequest {



    @NotBlank(message = "Customer name cannot be blank")
    private String cusName;
    @Email(message = "Invalid email")
    @NotBlank(message = "Email cannot be blank")
    private String email;

    @Pattern(regexp = "^[6-9][0-9]{9}$",message = "Invalid Phone number")
    @NotNull(message = "Phone number cannot be blank")
    private String phoneNo;




    private String description;

}
