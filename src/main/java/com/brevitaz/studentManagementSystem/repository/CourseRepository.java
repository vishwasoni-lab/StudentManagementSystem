package com.brevitaz.studentManagementSystem.repository;

import com.brevitaz.studentManagementSystem.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Long> {
}
