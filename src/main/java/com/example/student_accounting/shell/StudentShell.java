package com.example.student_accounting.shell;

import com.example.student_accounting.entity.Student;
import com.example.student_accounting.service.StudentService;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

import java.text.MessageFormat;
import java.util.List;

@ShellComponent
public class StudentShell {

    private final StudentService studentService;

    public StudentShell(StudentService studentService) {
        this.studentService = studentService;
    }

    @ShellMethod(key = "list", value = "List of all students")
    public String studentList() {
        List<Student> students = studentService.getAllStudent();

        if (students.isEmpty()) {
            return "List is Empty!";
        }

        StringBuilder builder = new StringBuilder("==List of students==\n");
        students.forEach(student -> builder.append("\t").append(student).append("\n"));
        return builder.toString();
    }

    @ShellMethod(key = "add", value = "Add new student")
    public String addStudent(@ShellOption(value = "--f") String firstName,
                             @ShellOption(value = "--l") String lastName,
                             @ShellOption(value = "--a") int age) {

        if (age <= 0 || age > 100) {
            return "Age should be from 1 to 100";
        }

        Student student = studentService.addStudent(firstName, lastName, age);
        return MessageFormat.format("Student: {0}",student);
    }

    @ShellMethod(key = "remove", value = "Delete student by ID")
    public String deleteById(@ShellOption(value = "--id") int id) {
        boolean removed = studentService.deleteById(id);
        return removed ?
                MessageFormat.format("Student with ID: {0} -- deleted!", id) :
                MessageFormat.format("Student with ID: {0} -- not found!", id);
    }

    @ShellMethod(key = "clear-students", value = "Delete all students")
    public String clear() {
        studentService.clear();
        return "All students deleted!";
    }
}
