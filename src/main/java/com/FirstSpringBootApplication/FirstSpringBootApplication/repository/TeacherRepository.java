package com.FirstSpringBootApplication.FirstSpringBootApplication.repository;

import com.FirstSpringBootApplication.FirstSpringBootApplication.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher,Integer> {
}
