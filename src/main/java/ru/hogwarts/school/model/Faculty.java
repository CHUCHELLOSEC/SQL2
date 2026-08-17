package ru.hogwarts.school.model;
//test
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Faculty {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String color;

    @OneToMany(mappedBy = "faculty")
    private List<Student> students = new ArrayList<>();   // обязательно инициализировать

    // Конструкторы
    public Faculty() {}

    public Faculty(String name, String color) {
        this.name = name;
        this.color = color;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public List<Student> getStudents() { return students; }   // <-- этот геттер должен возвращать List, а не void
    public void setStudents(List<Student> students) { this.students = students; }
}