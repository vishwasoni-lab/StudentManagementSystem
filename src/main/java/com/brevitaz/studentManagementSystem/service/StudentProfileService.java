package com.brevitaz.studentManagementSystem.service;

import com.brevitaz.studentManagementSystem.dto.StudentProfileDTO;
import com.brevitaz.studentManagementSystem.entity.Student;
import com.brevitaz.studentManagementSystem.entity.StudentProfile;
import com.brevitaz.studentManagementSystem.repository.StudentProfileRepository;
import com.brevitaz.studentManagementSystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentProfileService {

    private final StudentProfileRepository profileRepository;
    private final StudentRepository studentRepository;

    public StudentProfileService(StudentProfileRepository profileRepository,StudentRepository studentRepository){
        this.profileRepository = profileRepository;
        this.studentRepository = studentRepository;
    }

    public StudentProfile create(StudentProfileDTO dto, Long studentId){
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student Not Found!"));

        StudentProfile profile = new StudentProfile();
        profile.setId(dto.id);
        profile.setAddress(dto.address);
        profile.setPhone(dto.phone);
        profile.setStudent(student);

        return profileRepository.save(profile);
    }

    public List<StudentProfile> getAll(){
        return profileRepository.findAll();
    }

    public StudentProfile getById(Long id){
        return profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    public StudentProfile update(Long id, StudentProfileDTO dto){
        StudentProfile profile = getById(id);
        profile.setAddress(dto.address);
        profile.setPhone(dto.phone);
        return profileRepository.save(profile);
    }

    public void delete(Long id){
        profileRepository.deleteById(id);
    }
}