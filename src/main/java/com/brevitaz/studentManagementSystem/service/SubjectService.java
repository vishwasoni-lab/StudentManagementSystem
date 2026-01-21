package com.brevitaz.studentManagementSystem.service;

import com.brevitaz.studentManagementSystem.dto.SubjectDTO;
import com.brevitaz.studentManagementSystem.entity.Subject;
import com.brevitaz.studentManagementSystem.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository){
        this.subjectRepository = subjectRepository;
    }

    public Subject create(SubjectDTO dto){
        Subject subject = new Subject();
        subject.setId(dto.id);
        subject.setSubjectName(dto.subjectName);
        return subjectRepository.save(subject);
    }

    public List<Subject> getAll(){
        return subjectRepository.findAll();
    }

    public Subject getById(Long id){
        return subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("subject not found!"));
    }

    public Subject update(Long id, SubjectDTO dto){
        Subject subject = getById(id);
        subject.setSubjectName(dto.subjectName);
        return subjectRepository.save(subject);
    }

    public void delete(Long id){
        subjectRepository.deleteById(id);
    }
}
