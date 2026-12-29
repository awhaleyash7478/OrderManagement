package com.ecommerce.orderManagementSystem.services;

import com.ecommerce.orderManagementSystem.entity.Category;
import com.ecommerce.orderManagementSystem.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryManagement {
    private final CategoryRepository categoryRepository;
    @Transactional
    public String addCategory(String newCategory)
    {
        Category category=categoryRepository.findByCategory(newCategory);
        if(category!=null)
        {
            return "This category already exists";

        }else
        {
            Category category1=new Category();
            category1.setCategory(newCategory);
            categoryRepository.save(category1);
            return "Catgory added successfully";
        }

    }
    @Transactional
    public String updateCategory(String newCategory)
    {
       Category category=categoryRepository.findByCategory(newCategory);
       if(category!=null)
       {
         category.setCategory(newCategory);
         categoryRepository.save(category);
         return "Category updated Successfully";

       }else
       {
           return "Pls create this category first";
       }
    }
    public HashMap<Long,String>viewAllCategories()
    {

        List<Category> categories=new ArrayList<>();
        HashMap<Long,String>response=new LinkedHashMap<>();
        categories.addAll(categoryRepository.findAll());
        for(Category category:categories)
        {
            Category category1=categories.getFirst();
            response.put(category1.getCategoryId(),category1.getCategory());
            categories.removeFirst();


        }
        return response;

    }
    public Object searchCategory(String category){
        Category category1=categoryRepository.findByCategory(category);
        if(category1==null)
        {
            return "Category not exists";
        }
        return category1;

    }
    @Transactional
    public String deleteCategory(String category)
    {
        if(categoryRepository.deleteByCategory(category))
        {
            return "Category deleted Successfully";
        }else
        {
            return "Unable to delete the category";
        }
    }
    public Object viewProductByCategory(String searchCategory)
    {

        List<Category> categories=new ArrayList<>();
        HashMap<Long,String>response=new LinkedHashMap<>();
        if(categoryRepository.existsByCategory(searchCategory)) {
            categories.addAll(categoryRepository.searchByCategory(searchCategory));
            if (categories.isEmpty()) {
                return "No product exist in this category" + searchCategory;
            }
            for (Category category : categories) {
                Category category1 = categories.getFirst();
                response.put(category1.getProducts().getFirst().getProductID(), category1.getProducts().getFirst().getProductName());
                categories.removeFirst();


            }
            return response;
        }else
        {
            return "Category not exists";
        }
    }
}
