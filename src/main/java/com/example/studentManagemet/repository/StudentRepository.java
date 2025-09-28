package com.example.studentManagemet.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentManagemet.entity.Student;


public interface StudentRepository extends JpaRepository<Student, Long> {
}
