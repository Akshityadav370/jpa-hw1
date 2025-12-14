package com.learn_jpa.homework1.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    String name;

    @OneToOne(mappedBy = "student")
    AdmissionRecord admissionRecord;

    @ManyToMany(mappedBy = "students")
    Set<Subject> subjects = new HashSet<>();
}
