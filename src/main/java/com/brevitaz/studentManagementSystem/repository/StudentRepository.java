package com.brevitaz.studentManagementSystem.repository;

import com.brevitaz.studentManagementSystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
