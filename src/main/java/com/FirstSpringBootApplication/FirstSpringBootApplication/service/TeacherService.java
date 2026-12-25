package com.FirstSpringBootApplication.FirstSpringBootApplication.service;
import com.FirstSpringBootApplication.FirstSpringBootApplication.entity.Teacher;
import com.FirstSpringBootApplication.FirstSpringBootApplication.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    // Add teacher method
    public Teacher addTeacher(Teacher teacher){
//        Teacher teacherReturn = teacherRepository.save(teacher);
//        return teacherReturn;

        return teacherRepository.save(teacher);
    }

    public List<Teacher> getAllTeacher(){
        return teacherRepository.findAll();
    }

    public Teacher getSingleTeacher(int tid){
        return teacherRepository.findById(tid).orElse(null);
    }

    public boolean deleteTeacherRecord(int tid){ // tid = 101
//        if(!teacherRepository.existsById(tid)){
//            return false;
//        }

        teacherRepository.deleteById(tid); // tid = 101
        return true;
    }
}

//{
//    teacherId:101,
//        teacherName:Gayatri
//    teacherAge:26
//        }