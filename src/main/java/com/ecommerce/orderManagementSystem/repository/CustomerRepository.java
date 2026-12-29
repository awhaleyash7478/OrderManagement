package com.ecommerce.orderManagementSystem.repository;

import com.ecommerce.orderManagementSystem.entity.CustomerInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerInfo,Long> {
    boolean existsByCusName(String cusName);

    CustomerInfo searchByEmail(String email);
    CustomerInfo searchByPhoneNo(String phoneNo);

    CustomerInfo searchByCustomerID(Long customerID);

    CustomerInfo searchByCusName(String cusName);
}
