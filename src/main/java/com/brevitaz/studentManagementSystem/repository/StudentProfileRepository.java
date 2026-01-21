package com.brevitaz.studentManagementSystem.repository;

import com.brevitaz.studentManagementSystem.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentProfileRepository extends JpaRepository<StudentProfile,Long> {
}
