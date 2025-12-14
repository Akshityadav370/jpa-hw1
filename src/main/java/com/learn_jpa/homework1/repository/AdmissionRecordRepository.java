package com.learn_jpa.homework1.repository;

import com.learn_jpa.homework1.entity.AdmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AdmissionRecordRepository
        extends JpaRepository<AdmissionRecord, Long> {

    // 1. Find admission record by student ID
    Optional<AdmissionRecord> findByStudentId(Long studentId);

    // 2. Fetch admission record with student
    @Query("""
        SELECT ar FROM AdmissionRecord ar
        JOIN FETCH ar.student
        WHERE ar.id = :id
    """)
    Optional<AdmissionRecord> findWithStudent(@Param("id") Long id);
}
