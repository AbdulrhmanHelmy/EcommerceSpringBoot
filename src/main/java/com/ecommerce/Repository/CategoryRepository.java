package com.ecommerce.Repository;

import com.ecommerce.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category ,Integer> {
   Optional<Category> findByName(String categoryName);
}
