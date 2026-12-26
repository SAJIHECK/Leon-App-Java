package com.collage.leon.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.collage.leon.dao.ProgramDao;
import com.collage.leon.domain.Category;
import com.collage.leon.domain.Program;

@Service
public class ProgramService {

    @Autowired
    private ProgramDao programDao;
    @Autowired
    private CategoryService categoryService;

    // CREATE
    public Program createProgram(Program program) {
    	  if (program.getCategories() != null) {
              for (Category category : program.getCategories()) {
                  category.setProgramId(program.getId()); // 🔥 THIS LINE FIXES IT
              }
          }
        return programDao.save(program);
    }

    // GET ALL ACTIVE PROGRAMS
    public List<Program> getAllActivePrograms() {
         List<Program> programList=programDao.findByActiveTrue();
         for(Program program:programList) {
        	 program.setCategories(categoryService.getAllCategoryByPrograms(program.getId())); 
			}
         return programList;
    }

    // GET BY ID
    public Program getProgramById(Long id) {
        return programDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Program not found with id: " + id));
    }

    // UPDATE
    public Program updateProgram(Long id, Program updatedProgram) {
        Program existingProgram = getProgramById(id);

        existingProgram.setProgramName(updatedProgram.getProgramName());

        return programDao.save(existingProgram);
    }

    // SOFT DELETE (active = false)
    public void deleteProgram(Long id) {
        Program program = getProgramById(id);
        program.setActive(false);
        programDao.save(program);
    }
}
