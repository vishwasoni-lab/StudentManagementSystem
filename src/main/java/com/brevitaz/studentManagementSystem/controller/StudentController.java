package com.brevitaz.studentManagementSystem.controller;


import com.brevitaz.studentManagementSystem.dto.StudentDTO;
import com.brevitaz.studentManagementSystem.entity.Student;
import com.brevitaz.studentManagementSystem.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public Student create(@RequestBody StudentDTO dto){
        return studentService.create(dto);
    }

    @GetMapping
    public List<Student> getAll(){
        return studentService.getAll();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id){
        return studentService.getById(id);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody StudentDTO dto){
        return studentService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        studentService.delete(id);
        return "Student deleted successfully";
    }
}
