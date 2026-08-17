package ru.hogwarts.school.repository;
//test
import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Student;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // Поиск студентов, возраст которых находится между min и max
    List<Student> findByAgeBetween(int min, int max);
}