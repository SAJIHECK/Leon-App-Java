package com.collage.leon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.collage.leon.domain.Category;
import com.collage.leon.services.CategoryService;
@RestController
@RequestMapping("/category")
@CrossOrigin(origins = "http://localhost:4200")
public class CategoryController {
	
    @Autowired
    private CategoryService categoryService;
	  // CREATE PROGRAM
    @PostMapping("/create")
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        return ResponseEntity.ok(categoryService.createCategory(category));
    }

    // GET ALL ACTIVE PROGRAMS
    @GetMapping("/allcategory")
    public ResponseEntity<List<Category>> getAllCategoryByPrograms(Long id) {
        return ResponseEntity.ok(categoryService.getAllCategoryByPrograms(id));
    }
    
    @GetMapping("/getcategorybyprogram/{programId}")
    public ResponseEntity<List<Category>> getAllCategoryByProgram(
			@PathVariable Long programId) {
		return ResponseEntity.ok(categoryService.getAllCategoryByPrograms(programId));
	}
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
    	categoryService.deleteCategory(id);
        return ResponseEntity.ok().build();
    }
}
