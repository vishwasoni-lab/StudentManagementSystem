package com.brevitaz.studentManagementSystem.controller;

import com.brevitaz.studentManagementSystem.dto.StudentProfileDTO;
import com.brevitaz.studentManagementSystem.entity.StudentProfile;
import com.brevitaz.studentManagementSystem.service.StudentProfileService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profiles")
public class StudentProfileController {

    private final StudentProfileService profileService;

    public StudentProfileController(StudentProfileService profileService){
        this.profileService = profileService;
    }

    @PostMapping("/student/{studentId}")
    public StudentProfile create(@PathVariable Long studentId, @RequestBody StudentProfileDTO dto){
        return profileService.create(dto,studentId);
    }

    @GetMapping
    public List<StudentProfile> getAll(){
        return profileService.getAll();
    }

    @PutMapping("/{id}")
    public StudentProfile update(@PathVariable Long id, @RequestBody StudentProfileDTO dto){
        return profileService.update(id,dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        profileService.delete(id);
        return "Student profile deleted successfully";
    }
}
