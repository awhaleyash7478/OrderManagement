package com.ecommerce.orderManagementSystem.controller;

import com.ecommerce.orderManagementSystem.dto.UpdateProduct;
import com.ecommerce.orderManagementSystem.entity.Product;
import com.ecommerce.orderManagementSystem.services.ProductManagement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {
    private  final ProductManagement productManagement;
    @PostMapping
    public String addProduct(@RequestBody  Product product)
    {
        return productManagement.addProduct(product);
    }
    @PutMapping("/update/{productName}")
    public String upateProduct(@RequestBody UpdateProduct product, @PathVariable String productName)
    {
        return productManagement.updateProduct(product,productName);

    }
    @GetMapping("/search/{productName}")
    public Object searchProductByName(@PathVariable  String productName)
    {
        return productManagement.searchProductbyNameorBrand(productName);
    }
    @GetMapping("/filter/{category}")
    public Object filterByCategory(@PathVariable String category)
    {
        return productManagement.filterByCategory(category);
    }
}
