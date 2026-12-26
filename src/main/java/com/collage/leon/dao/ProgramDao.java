package com.collage.leon.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collage.leon.domain.Program;

public interface ProgramDao extends JpaRepository<Program, Long> {

    // Fetch only active programs
    List<Program> findByActiveTrue();
}
