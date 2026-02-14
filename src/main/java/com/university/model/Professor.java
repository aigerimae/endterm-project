package com.university.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                // Генерирует геттеры, сеттеры, equals, hashCode, toString (п. 1)
@Builder             // Реализует паттерн Builder (п. 9)
@NoArgsConstructor   // Пустой конструктор
@AllArgsConstructor  // Конструктор со всеми полями
public class Professor {
    private Long id;
    private String name;
    private String email;
    private String department;
}