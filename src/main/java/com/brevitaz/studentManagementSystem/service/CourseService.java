package com.brevitaz.studentManagementSystem.service;

import com.brevitaz.studentManagementSystem.dto.CourseDTO;
import com.brevitaz.studentManagementSystem.entity.Course;
import com.brevitaz.studentManagementSystem.entity.Student;
import com.brevitaz.studentManagementSystem.repository.CourseRepository;
import com.brevitaz.studentManagementSystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public CourseService(CourseRepository courseRepository, StudentRepository studentRepository){
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    public Course create(CourseDTO dto, Long studentId){
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found!"));

        Course course = new Course();
        course.setId(dto.id);
        course.setCourseName(dto.courseName);
        course.setStudent(student);

        return courseRepository.save(course);
    }

    public List<Course> getAll(){
        return courseRepository.findAll();
    }

    public Course getById(Long id){
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found!"));
    }

    public Course update(Long id, CourseDTO dto){
        Course course = getById(id);
        course.setCourseName(dto.courseName);
        return courseRepository.save(course);
    }

    public void delete(Long id){
        courseRepository.deleteById(id);
    }
}
