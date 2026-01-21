package com.brevitaz.studentManagementSystem.service;


import com.brevitaz.studentManagementSystem.dto.StudentDTO;
import com.brevitaz.studentManagementSystem.entity.Student;
import com.brevitaz.studentManagementSystem.entity.Subject;
import com.brevitaz.studentManagementSystem.repository.StudentRepository;
import com.brevitaz.studentManagementSystem.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    public StudentService(StudentRepository studentRepository, SubjectRepository subjectRepository){
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    public Student create(StudentDTO dto){
        Student student = new Student();
        student.setId(dto.id);
        student.setName(dto.name);
        student.setEmail(dto.email);
        student.setAge(dto.age);

        if (dto.subjectIds != null){
            Set<Subject> subjects = new HashSet<>(subjectRepository.findAllById(dto.subjectIds));
            student.setSubjects(subjects);
        }

        return studentRepository.save(student);
    }

    public List<Student> getAll(){
        return studentRepository.findAll();
    }

    public Student getById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student update(Long id, StudentDTO dto){
        Student student = getById(id);
        student.setName(dto.name);
        student.setEmail(dto.email);
        student.setAge(dto.age);
        return studentRepository.save(student);
    }

    public void delete(Long id){
        studentRepository.deleteById(id);
    }
}
