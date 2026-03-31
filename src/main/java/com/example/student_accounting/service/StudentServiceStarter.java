package com.example.student_accounting.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty("app.student-service.enabled")
public class StudentServiceStarter {

    private final StudentService studentService;

    public StudentServiceStarter(StudentService studentService) {
        this.studentService = studentService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void startStudentEvent() {
        System.out.println("Initialization test data:\n");
        studentService.addStudent("Mill", "Moll", 32);
        studentService.addStudent("Mike", "Vazovski", 24);
        studentService.addStudent("Sally", "Sallyman", 25);
    }
}
