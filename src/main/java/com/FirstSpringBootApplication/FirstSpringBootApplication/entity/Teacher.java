package com.FirstSpringBootApplication.FirstSpringBootApplication.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="teacher")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
public class Teacher {

    @Id
    @Column(name="teacher_id")
    int teacherId;

    @Column(name="teacher_name")
    String teacherName;

    @Column(name="teacher_age")
    int teacherAge;

    public Teacher() {
    }

    public Teacher(int teacherId, String teacherName, int teacherAge) {
        this.teacherId = teacherId;
        this.teacherName = teacherName;
        this.teacherAge = teacherAge;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public int getTeacherAge() {
        return teacherAge;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public void setTeacherAge(int teacherAge) {
        this.teacherAge = teacherAge;
    }
}
