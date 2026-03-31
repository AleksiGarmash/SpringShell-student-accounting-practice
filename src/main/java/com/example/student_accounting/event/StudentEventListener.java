package com.example.student_accounting.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class StudentEventListener {

    @EventListener
    public void listenCreate(StudentCreateEvent studentCreateEvent) {
        System.out.println("Student created!");
    }

    @EventListener
    public void listenDelete(StudentDeleteEvent studentDeleteEvent) {
        System.out.println("Student deleted!");
    }
}
