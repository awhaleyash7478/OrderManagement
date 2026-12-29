package com.ecommerce.orderManagementSystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;


@Data

public class UpdateCustomer {

    private String cusName;
    @Email(message = "Invalid email")

    private String email;

    @Pattern(regexp = "^[6-9][0-9]{9}$",message = "Invalid Phone number")

    private String phoneNo;




    private String description;
}
