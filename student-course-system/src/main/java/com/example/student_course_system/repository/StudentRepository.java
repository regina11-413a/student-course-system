package com.example.student_course_system.repository;
import com.example.student_course_system.entity.Course;
import com.example.student_course_system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
}

