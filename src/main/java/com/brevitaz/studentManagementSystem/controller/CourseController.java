package com.brevitaz.studentManagementSystem.controller;

import com.brevitaz.studentManagementSystem.dto.CourseDTO;
import com.brevitaz.studentManagementSystem.entity.Course;
import com.brevitaz.studentManagementSystem.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @PostMapping("/student/{studentId}")
    public Course create(@PathVariable Long studentId, @RequestBody CourseDTO dto){
        return courseService.create(dto, studentId);
    }

    @GetMapping
    public List<Course> getAll(){
        return courseService.getAll();
    }

    @GetMapping("/{id}")
    public Course getById(@PathVariable Long id){
        return courseService.getById(id);
    }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @RequestBody CourseDTO dto){
        return courseService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        courseService.delete(id);
        return "Course deleted successfully!";
    }
}
