package com.ecommerce.orderManagementSystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CurrentTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Builder
@AllArgsConstructor
@Data
@NoArgsConstructor

public class CustomerInfo {


           @Id
           @GeneratedValue (strategy = GenerationType.IDENTITY)
   private  Long customerID;
@NotBlank(message = "Customer name cannot be blank")
    private String cusName;
@Email(message = "Invalid email")
    @NotBlank(message = "Email cannot be blank")
    private String email;

@Pattern(regexp = "^[6-9][0-9]{9}$",message = "Invalid Phone number")
@NotNull(message = "Phone number cannot be blank")
private String phoneNo;
@CurrentTimestamp
private LocalDateTime regDateTime;
public enum cusStatus
{
    ACTIVE,
    INACTIVE
}
    @Builder.Default
@Enumerated(EnumType.STRING)
private cusStatus status=cusStatus.ACTIVE;

private String description;
@OneToMany (mappedBy = "customerInfo",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<OrderHistory> orders;

}
