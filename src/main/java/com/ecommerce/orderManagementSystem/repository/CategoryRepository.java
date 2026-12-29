package com.ecommerce.orderManagementSystem.repository;

import com.ecommerce.orderManagementSystem.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
    Category findByCategory(String category);

    boolean deleteByCategory(String category);

    List<Category> searchByCategory(String category);

    boolean existsByCategory(String category);
}
