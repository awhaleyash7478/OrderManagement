package com.ecommerce.orderManagementSystem.dto;

import com.ecommerce.orderManagementSystem.entity.Category;
import com.ecommerce.orderManagementSystem.entity.Product;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class UpdateProduct {




        private String productName;

        private String brand;



        private String description;
        @Positive(message = "Invalid purchase price")
        private double purchaseprice;
        @Positive(message = "Invalid selling price")

        private  double sellingprice;
        public enum ProductStatus
        {
            ACTIVE, INACTIVE, DISCONTINUED
        }
        @Enumerated(EnumType.STRING)
        Product.ProductStatus status= Product.ProductStatus.ACTIVE;


}
