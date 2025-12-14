package com.learn_jpa.homework1.repository;

import com.learn_jpa.homework1.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

    // 1. Find all subjects taught by a professor
    List<Subject> findByProfessorId(Long professorId);

    // 2. Fetch subject with students
    @Query("""
        SELECT s FROM Subject s
        JOIN FETCH s.students
        WHERE s.id = :id
    """)
    Optional<Subject> findSubjectWithStudents(@Param("id") Long id);

    // 3. Find subjects taken by a student
    @Query("""
        SELECT s FROM Subject s
        JOIN s.students st
        WHERE st.id = :studentId
    """)
    List<Subject> findSubjectsByStudentId(@Param("studentId") Long studentId);
}
