package com.ecommerce.orderManagementSystem.services;

import com.ecommerce.orderManagementSystem.dto.CustomerRequest;
import com.ecommerce.orderManagementSystem.dto.CustomerResponse;
import com.ecommerce.orderManagementSystem.dto.UpdateCustomer;
import com.ecommerce.orderManagementSystem.entity.CustomerInfo;
import com.ecommerce.orderManagementSystem.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;

@RequiredArgsConstructor
@Service
public class CustomerServices {
    private final CustomerRepository customerRepository;



    public String registerCustomer(CustomerRequest customerRequest)
    {
        String cusName=customerRequest.getCusName();
        if(customerRepository.existsByCusName(cusName))
        {
            return "Account with this name already exists";
        }
        LocalDateTime localDateTime=LocalDateTime.now();
      CustomerInfo  customerInfo=CustomerInfo.builder()
              .cusName(customerRequest.getCusName())
              .description(customerRequest.getDescription())
              .email(customerRequest.getEmail())
              .phoneNo(customerRequest.getPhoneNo())
              .regDateTime(localDateTime)


                .build();
        customerRepository.save(customerInfo);
      return "Registered Successfully";



    }
    public HashMap<String, UpdateCustomer>updateCustomer(UpdateCustomer updateCustomer, String cusName) {
        HashMap<String, UpdateCustomer> response = new HashMap<>();
        if (!customerRepository.existsByCusName(cusName)) {
            response.put("Acoount not exists", null);
            return response;
        } else {
            CustomerInfo customerInfo = customerRepository.searchByCusName(cusName);

            customerInfo.setCusName(updateCustomer.getCusName());
            customerInfo.setPhoneNo(updateCustomer.getPhoneNo());
            customerInfo.setEmail(updateCustomer.getEmail());
            customerInfo.setDescription(updateCustomer.getDescription());

            customerRepository.save(customerInfo);

            response.put("Account updated Successfully", updateCustomer);
            return response;
        }
    }

    public CustomerResponse searchCustomer(String value)
    {
        CustomerInfo customerInfo;

        if(value.matches("^[6-9][0-9]{9}$"))
        {
          customerInfo=  customerRepository.searchByPhoneNo(value);


        }else if(value.matches("^[A-Za-z]+(\\s[A-Za-z]+)*$"))
        {
            customerInfo=customerRepository.searchByCusName(value.trim());

        }else if(value.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
        {
            customerInfo=customerRepository.searchByEmail(value);
        }else
        {
            customerInfo=customerRepository.searchByCustomerID(Long.parseLong(value));
        }
    return     mapCustomerEntitytoCustomerResponse(customerInfo);
    }
    public CustomerResponse mapCustomerEntitytoCustomerResponse(CustomerInfo customerInfo)
    {
        return CustomerResponse.builder()
                .cusName(customerInfo.getCusName())
                .customerID(customerInfo.getCustomerID())
                .email(customerInfo.getEmail())
                .description(customerInfo.getDescription())
                .phoneNo(customerInfo.getPhoneNo())

                .build();

    }


}
