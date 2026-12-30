package com.ecommerce.orderManagementSystem.services;

import com.ecommerce.orderManagementSystem.dto.UpdateProduct;
import com.ecommerce.orderManagementSystem.entity.Category;
import com.ecommerce.orderManagementSystem.entity.Product;
import com.ecommerce.orderManagementSystem.repository.CategoryRepository;
import com.ecommerce.orderManagementSystem.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductManagement
{

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public String addProduct(Product product)
    {
        Category category;
        if(categoryRepository.existsByCategory(product.getCategoryName()))
        {
            if(productRepository.existsByProductName(product.getProductName()))
            {
                return "Product already exists";

            }

         category=categoryRepository.findByCategory(product.getCategoryName());
            product.setCategory(category);


            productRepository.save(product);
            return "Product added successfully";
        }else

        {
            return "Category not exists";

        }

    }
    public String updateProduct(UpdateProduct updateProduct,String productName)
    {
        if(productRepository.existsByProductName(productName))
        {
            Product product=productRepository.findByProductName(productName);
            product.setBrand(updateProduct.getBrand());
            product.setDescription(updateProduct.getDescription());
            product.setProductName(updateProduct.getProductName());
            product.setSellingprice(updateProduct.getSellingprice());
            product.setPurchaseprice(updateProduct.getPurchaseprice());
            product.setStatus(updateProduct.getStatus());
            productRepository.save(product);
            return "Product updated successfully";
        }else
        {
            return "Product not exists";
        }


    }

    public Object searchProductbyNameorBrand(String value)
    {
        List<Product>products=new ArrayList<>();
        if(productRepository.existsByProductName(value))
        {
            return productRepository.findByProductName(value);

        }else if(productRepository.existsByBrand(value))
        {
          return productRepository.findAllByBrand(value);



        }else
        {
            return "No such product exists";
        }
    }
    public Object  filterByCategory(String value)
    {
        if(value.matches("^[A-Za-z]+(\\s[A-Za-z]+)*$")) {
            return productRepository.findAllByCategory(value);
        }else if(value.matches("^[0-9]+(\\.[0-9]+)?$"))
        {

            Pageable pageable = PageRequest.of(0,10);
                    Page<Product>products=productRepository.findAllBySellingpriceLessThanEqual(Double.parseDouble(value),pageable);
return products;
        }else
        {
            return "Invalid input";
        }
        }



        


   
    


}
