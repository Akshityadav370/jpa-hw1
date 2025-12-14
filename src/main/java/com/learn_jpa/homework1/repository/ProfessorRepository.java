package com.learn_jpa.homework1.repository;

import com.learn_jpa.homework1.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    // 1. Find professor by title
    Optional<Professor> findByTitle(String title);

    // 2. Fetch professor with all subjects (avoid LazyInitializationException)
    @Query("""
        SELECT p FROM Professor p
        JOIN FETCH p.subjects
        WHERE p.id = :id
    """)
    Optional<Professor> findProfessorWithSubjects(@Param("id") Long id);

    // 3. Find professors teaching a given subject
    @Query("""
        SELECT DISTINCT p FROM Professor p
        JOIN p.subjects s
        WHERE s.title = :subjectTitle
    """)
    List<Professor> findBySubjectTitle(@Param("subjectTitle") String subjectTitle);
}
