package com.learn_jpa.homework1.repository;

import com.learn_jpa.homework1.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}