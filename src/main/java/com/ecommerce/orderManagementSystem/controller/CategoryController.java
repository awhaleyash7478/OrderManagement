package com.ecommerce.orderManagementSystem.controller;

import com.ecommerce.orderManagementSystem.services.CategoryManagement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {
    private  final CategoryManagement categoryManagement;
    @PostMapping("/{category}")
    public String addCategory(@PathVariable String category)
    {
        return categoryManagement.addCategory(category);

    }
    @PatchMapping("/update/{newCategory}")
    public String updateCategory(@PathVariable String newCategory)
    {
        return categoryManagement.updateCategory(newCategory);
    }
    @GetMapping("/all")
    public HashMap<Long,String>viewAllCategories()
    {
        return categoryManagement.viewAllCategories();
    }
    @GetMapping("/search")
    public Object searchCategory(@PathVariable  String category)
    {
        return categoryManagement.searchCategory(category);
    }
    @DeleteMapping("/delete/{category}")
    public String deleteCategory(@PathVariable  String category)
    {
        return categoryManagement.deleteCategory(category);
    }
    @GetMapping("/productByCategory/{category}")
    public Object viewAllProductsByCategory(@PathVariable String category)
    {
        return categoryManagement.viewProductByCategory(category);
    }

}
