package com.university.repository;

import com.university.model.Course;
import com.university.model.Professor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProfessorRepositoryImpl implements CrudRepository<Professor, Long> {

    @Autowired
    private DataSource dataSource;

    // --- Методы для работы с Профессорами ---

    @Override
    public void save(Professor professor) {
        // Используем PreparedStatement (п. 5 требований) для защиты от SQL-инъекций
        String sql = "INSERT INTO professors (name, email, department) VALUES (?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, professor.getName());
            ps.setString(2, professor.getEmail());
            ps.setString(3, professor.getDepartment());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Professor> findAll() {
        List<Professor> professors = new ArrayList<>();
        String sql = "SELECT * FROM professors";
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Используем Builder (п. 9 требований)
                professors.add(Professor.builder()
                        .id(rs.getLong("id"))
                        .name(rs.getString("name"))
                        .email(rs.getString("email"))
                        .department(rs.getString("department"))
                        .build());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return professors;
    }

    // --- Новый метод для работы с Курсами (Агрегация п. 11) ---

    public List<Course> findCoursesByProfessorId(Long professorId) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE professor_id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, professorId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    courses.add(Course.builder()
                            .id(rs.getLong("id"))
                            .title(rs.getString("title"))
                            .credits(rs.getInt("credits"))
                            .professorId(rs.getLong("professor_id"))
                            .build());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }

    // Остальные методы можно оставить пустыми или дописать позже
    @Override public Optional<Professor> findById(Long id) { return Optional.empty(); }
    @Override public void update(Professor entity) {}
    @Override public void deleteById(Long id) {}
}