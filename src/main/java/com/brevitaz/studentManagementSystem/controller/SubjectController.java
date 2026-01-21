package com.brevitaz.studentManagementSystem.controller;

import com.brevitaz.studentManagementSystem.dto.SubjectDTO;
import com.brevitaz.studentManagementSystem.entity.Subject;
import com.brevitaz.studentManagementSystem.service.SubjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService){
        this.subjectService = subjectService;
    }

    @PostMapping
    public Subject create(@RequestBody SubjectDTO dto){
        return subjectService.create(dto);
    }

    @GetMapping
    public List<Subject> getAll(){
        return subjectService.getAll();
    }

    @GetMapping("/{id}")
    public Subject getById(@PathVariable Long id){
        return subjectService.getById(id);
    }

    @PutMapping("/{id}")
    public Subject update(@PathVariable Long id, @RequestBody SubjectDTO dto){
        return subjectService.update(id,dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        subjectService.delete(id);
        return "Subject deleted successfully";
    }
}
