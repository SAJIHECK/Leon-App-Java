package com.collage.leon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.collage.leon.domain.Program;
import com.collage.leon.services.ProgramService;

@RestController
@RequestMapping("/programs")
@CrossOrigin(origins = "http://localhost:4200")
public class ProgramController {

    @Autowired
    private ProgramService programService;

    // CREATE PROGRAM
    @PostMapping("/create")
    public ResponseEntity<Program> createProgram(@RequestBody Program program) {
        return ResponseEntity.ok(programService.createProgram(program));
    }

    // GET ALL ACTIVE PROGRAMS
    @GetMapping("/active")
    public ResponseEntity<List<Program>> getAllActivePrograms() {
        return ResponseEntity.ok(programService.getAllActivePrograms());
    }

    // GET PROGRAM BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Program> getProgramById(@PathVariable Long id) {
        return ResponseEntity.ok(programService.getProgramById(id));
    }

    // UPDATE PROGRAM
    @PutMapping("/{id}")
    public ResponseEntity<Program> updateProgram(
            @PathVariable Long id,
            @RequestBody Program program) {
        return ResponseEntity.ok(programService.updateProgram(id, program));
    }

    // SOFT DELETE PROGRAM
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgram(@PathVariable Long id) {
        programService.deleteProgram(id);
        return ResponseEntity.ok().build();
    }
}
