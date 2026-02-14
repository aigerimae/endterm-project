package com.university.dto;

import com.university.model.Course;
import com.university.model.Professor;
import lombok.Data;
import java.util.List;

@Data
public class ProfessorDTO {
    private Professor professor;
    private List<Course> courses;
}
