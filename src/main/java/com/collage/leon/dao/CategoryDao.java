package com.collage.leon.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collage.leon.domain.Category;

public interface CategoryDao extends JpaRepository<Category, Long>{
    List<Category> findByProgramIdAndActiveTrue(Long programId);
}
