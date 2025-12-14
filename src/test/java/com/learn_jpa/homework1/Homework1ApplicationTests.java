package com.learn_jpa.homework1;

import com.learn_jpa.homework1.entity.AdmissionRecord;
import com.learn_jpa.homework1.entity.Professor;
import com.learn_jpa.homework1.entity.Subject;
import com.learn_jpa.homework1.repository.AdmissionRecordRepository;
import com.learn_jpa.homework1.repository.ProfessorRepository;
import com.learn_jpa.homework1.repository.SubjectRepository;
import com.learn_jpa.homework1.service.ProfessorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class Homework1ApplicationTests {

    @Autowired
    ProfessorService professorService;

    @Autowired
    ProfessorRepository professorRepository;

    @Autowired
    SubjectRepository subjectRepository;

    @Autowired
    AdmissionRecordRepository admissionRecordRepository;

	@Test
	void contextLoads() {
	}

    @Test
    void testMyFeatures() {
        professorService.createData();

        Professor p = professorRepository
                .findProfessorWithSubjects(1L)
                .orElseThrow();

        p.getSubjects().forEach(s -> System.out.println(s.getTitle()));

        List<Subject> subjects =
                subjectRepository.findSubjectsByStudentId(1L);
        System.out.println("subjects "+ subjects);

        Subject subject = subjectRepository
                .findSubjectWithStudents(1L)
                .orElseThrow();

        subject.getStudents().forEach(st -> System.out.println(st.getName()));

        AdmissionRecord record =
                admissionRecordRepository.findByStudentId(1L).orElseThrow();
        System.out.println("record "+record);
    }

}
