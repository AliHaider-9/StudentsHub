package com.example.studenthub;


public class Course {
    final long id;
    final String title, teacher;

    Course(long id, String title, String teacher) {
        this.id = id;
        this.title = title;
        this.teacher = teacher;
    }
}
