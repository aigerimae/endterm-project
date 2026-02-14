package com.university.controller;

import com.university.dto.ProfessorDTO;
import com.university.model.Professor;
import com.university.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professors")
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    // Список всех профессоров: http://localhost:8080/professors
    @GetMapping
    public List<Professor> getAll() {
        return professorService.getAllProfessors();
    }

    // Детали конкретного профессора: http://localhost:8080/professors/1/details
    @GetMapping("/{id}/details")
    public ProfessorDTO getDetails(@PathVariable Long id) {
        return professorService.getProfessorFullDetails(id);
    }

    @PostMapping
    public void create(@RequestBody Professor professor) {
        professorService.addProfessor(professor);
    }
}