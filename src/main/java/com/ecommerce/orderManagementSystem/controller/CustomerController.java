package com.ecommerce.orderManagementSystem.controller;

import com.ecommerce.orderManagementSystem.dto.CustomerRequest;
import com.ecommerce.orderManagementSystem.dto.CustomerResponse;
import com.ecommerce.orderManagementSystem.dto.UpdateCustomer;
import com.ecommerce.orderManagementSystem.services.CustomerServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {
    private  final CustomerServices customerServices;
    @PostMapping
    public String registerCustomer(@RequestBody@Valid CustomerRequest customerRequest)
    {
        return customerServices.registerCustomer(customerRequest);
    }
    @PatchMapping("/update/{cusName}")
   public HashMap<String,UpdateCustomer>updateCustomer(@RequestBody @Valid UpdateCustomer updateCustomer, @PathVariable String cusName)
   {
       return customerServices.updateCustomer(updateCustomer,cusName);
   }
   @GetMapping("/search/{value}")
   public CustomerResponse searchCustomer(@PathVariable String value)

   {
       return customerServices.searchCustomer(value);
   }

}

