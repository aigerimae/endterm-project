package com.university.controller;

import com.university.model.Professor;
import com.university.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/view")
public class ViewController {

    @Autowired
    private ProfessorService professorService;

    // Метод для отображения страницы со списком
    @GetMapping("/professors")
    public String showProfessorsPage(Model model) {
        model.addAttribute("professorsList", professorService.getAllProfessors());
        return "professors";
    }

    // Метод для обработки формы добавления
    @PostMapping("/professors/add")
    public String addProfessor(@RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String department) {

        // Создаем объект через Builder (как в требованиях задания)
        Professor newProf = Professor.builder()
                .name(name)
                .email(email)
                .department(department)
                .build();

        // Сохраняем в базу через сервис
        professorService.addProfessor(newProf);

        // Перенаправляем пользователя обратно на список, чтобы увидеть результат
        return "redirect:/view/professors";
    }
}