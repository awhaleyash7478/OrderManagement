package com.ecommerce.orderManagementSystem.repository;

import com.ecommerce.orderManagementSystem.entity.Category;
import com.ecommerce.orderManagementSystem.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Collection;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product ,Long> {


    boolean existsByProductName(String productName);

    Product findByProductName(String productName);

    boolean existsByBrand(String value);


    List<Product> findAllByBrand(String value);

    List<Product> findAllByCategory(String  category);

    Page<Product> findAllBySellingpriceLessThanEqual(double sellingprice, Pageable pageable);
}
