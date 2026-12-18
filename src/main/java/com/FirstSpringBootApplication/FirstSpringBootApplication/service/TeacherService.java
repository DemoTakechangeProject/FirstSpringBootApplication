package com.FirstSpringBootApplication.FirstSpringBootApplication.service;
import com.FirstSpringBootApplication.FirstSpringBootApplication.entity.Teacher;
import com.FirstSpringBootApplication.FirstSpringBootApplication.repository.TeacherRepository;
import org.springframework.stereotype.Service;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    // Add teacher method
    public Teacher addTeacher(Teacher teacher){
        Teacher teacherReturn = teacherRepository.save(teacher);
        return teacherReturn;
    }
}

//{
//    teacherId:101,
//        teacherName:Gayatri
//    teacherAge:26
//        }