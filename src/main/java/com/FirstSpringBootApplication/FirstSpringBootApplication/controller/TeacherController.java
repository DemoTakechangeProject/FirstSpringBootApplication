package com.FirstSpringBootApplication.FirstSpringBootApplication.controller;

import com.FirstSpringBootApplication.FirstSpringBootApplication.entity.Teacher;
import com.FirstSpringBootApplication.FirstSpringBootApplication.service.TeacherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
//        Teacher return_obj = teacherService.addTeacher(teacher);
//        return return_obj;

          return teacherService.addTeacher(teacher);
    }

    // Get all teacher record
    @GetMapping("/all")
    public List<Teacher> getTeachers(){
        return teacherService.getAllTeacher();
    }

    @GetMapping("/findbyid/{tid}")
    public Teacher getTeacherById(@PathVariable int tid)
    {
        return teacherService.getSingleTeacher(tid);
    }

    @DeleteMapping("/delete/{tid}")// 101
    public String deleteTeacher(@PathVariable int tid){ // tid = 101
        if(teacherService.deleteTeacherRecord(tid)) {
            return "Teacher deleted successfully!";
        }
        return "";
    }
}

// http://localhost:8080/teacher/findbyid/101

//{ /teacher/add
//    teacherId:101,
//        teacherName:Gayatri
//    teacherAge:26
//        }