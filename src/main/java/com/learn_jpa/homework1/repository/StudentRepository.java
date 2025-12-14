package com.learn_jpa.homework1.repository;

import com.learn_jpa.homework1.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // 1. Find student by name
    Optional<Student> findByName(String name);

    // 2. Fetch student with subjects
    @Query("""
        SELECT DISTINCT s FROM Student s
        JOIN FETCH s.subjects
        WHERE s.id = :id
    """)
    Optional<Student> findStudentWithSubjects(@Param("id") Long id);

    // 3. Fetch student with admission record
    @Query("""
        SELECT s FROM Student s
        JOIN FETCH s.admissionRecord
        WHERE s.id = :id
    """)
    Optional<Student> findStudentWithAdmission(@Param("id") Long id);
}
