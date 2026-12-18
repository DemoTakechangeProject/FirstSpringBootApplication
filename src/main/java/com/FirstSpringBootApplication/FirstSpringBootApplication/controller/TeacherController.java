package com.FirstSpringBootApplication.FirstSpringBootApplication.controller;

import com.FirstSpringBootApplication.FirstSpringBootApplication.entity.Teacher;
import com.FirstSpringBootApplication.FirstSpringBootApplication.service.TeacherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teacher")
@CrossOrigin(origins = "http://localhost:5173")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/add")
    public Teacher addTeacher(@RequestBody Teacher teacher){
        Teacher return_obj = teacherService.addTeacher(teacher);
        return return_obj;
    }
}

//{ /teacher/add
//    teacherId:101,
//        teacherName:Gayatri
//    teacherAge:26
//        }