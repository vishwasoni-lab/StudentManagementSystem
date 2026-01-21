package com.brevitaz.studentManagementSystem.dto;

import java.util.Set;

public class StudentDTO {

    public Long id;
    public String name;
    public String email;
    public int age;

    public Set<Long> subjectIds;
}
