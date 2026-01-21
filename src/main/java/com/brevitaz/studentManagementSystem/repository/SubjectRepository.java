package com.brevitaz.studentManagementSystem.repository;

import com.brevitaz.studentManagementSystem.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject,Long> {
}
