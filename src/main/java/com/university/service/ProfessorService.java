package com.university.service;

import com.university.dto.ProfessorDTO;
import com.university.model.Course;
import com.university.model.Professor;
import com.university.repository.ProfessorRepositoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepositoryImpl professorRepository;

    // Получаем всех профессоров и используем Stream API (п. 9)
    public List<Professor> getAllProfessors() {
        return professorRepository.findAll().stream()
                // Пример фильтрации: только те, у кого заполнено имя
                .filter(p -> p.getName() != null && !p.getName().isEmpty())
                .collect(Collectors.toList());
    }

    // Собираем полную информацию о профессоре и его курсах (Агрегация п. 11)
    public ProfessorDTO getProfessorFullDetails(Long professorId) {
        // Ищем профессора в списке всех профессоров через Stream
        Professor professor = professorRepository.findAll().stream()
                .filter(p -> p.getId().equals(professorId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Professor with ID " + professorId + " not found"));

        // Получаем курсы из репозитория
        List<Course> courses = professorRepository.findCoursesByProfessorId(professorId);

        // Упаковываем в DTO
        ProfessorDTO dto = new ProfessorDTO();
        dto.setProfessor(professor);
        dto.setCourses(courses);

        return dto;
    }

    public void addProfessor(Professor professor) {
        professorRepository.save(professor);
    }
}