package com.learn_jpa.homework1.service;

import com.learn_jpa.homework1.entity.Professor;
import com.learn_jpa.homework1.entity.Student;
import com.learn_jpa.homework1.entity.Subject;
import com.learn_jpa.homework1.repository.ProfessorRepository;
import com.learn_jpa.homework1.repository.StudentRepository;
import com.learn_jpa.homework1.repository.SubjectRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final SubjectRepository subjectRepository;
    private final StudentRepository studentRepository;

    @Transactional
    public void createData() {

        Professor prof = new Professor();
        prof.setTitle("Dr. Smith");

        Subject math = new Subject();
        math.setTitle("Math");
        math.setProfessor(prof);

        Student student = new Student();
        student.setName("Alice");

        math.getStudents().add(student);
        student.getSubjects().add(math);

        professorRepository.save(prof);
        subjectRepository.save(math);
        studentRepository.save(student);
    }

}
