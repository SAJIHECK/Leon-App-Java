package com.collage.leon.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.collage.leon.dao.CategoryDao;
import com.collage.leon.domain.Category;
@Service
public class CategoryService {


    @Autowired
    private CategoryDao categoryDao;

    // CREATE
    public Category createCategory(Category category) {
        return categoryDao.save(category);
    }

    // GET ALL ACTIVE PROGRAMS
    public List<Category> getAllCategoryByPrograms(Long id) {
        return categoryDao.findByProgramIdAndActiveTrue(id);
    }
    
    // GET BY ID
    public Category getCategoryById(Long id) {
        return categoryDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Program not found with id: " + id));
    }

    // SOFT DELETE (active = false)
    public void deleteCategory(Long id) {
    	Category category = getCategoryById(id);
    	category.setActive(false);
    	categoryDao.save(category);
    }
}
