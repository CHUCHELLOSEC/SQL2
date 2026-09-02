package ru.hogwarts.school.service;
//test
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Добавление студента
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Получение студента по ID
    public Optional<Student> getStudent(Long id) {
        return studentRepository.findById(id);
    }

    // Получение всех студентов
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Обновление студента
    public Student updateStudent(Student student) {
        if (studentRepository.existsById(student.getId())) {
            return studentRepository.save(student);
        }
        return null;
    }

    // Удаление студента
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // НОВЫЙ МЕТОД: поиск студентов по возрасту (от min до max)
    public List<Student> getStudentsByAgeBetween(int min, int max) {
        return studentRepository.findByAgeBetween(min, max);
    }

    // НОВЫЙ МЕТОД: получить факультет студента
    public Faculty getFacultyByStudentId(Long studentId) {
        return (Faculty) studentRepository.findById(studentId)
                .map(Student::getFaculty)
                .orElse(null);
    }
}