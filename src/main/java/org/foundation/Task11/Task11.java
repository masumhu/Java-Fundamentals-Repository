package org.foundation.Task11;

import java.util.ArrayList;
import java.util.List;

class Student {

    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    String getGrade(int marks) {
        if (marks >= 40) {
            return "Pass";
        } else {
            return "Fail";
        }
    }
}

public class Task11 {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Shivam", 85));
        students.add(new Student("Rahul", 35));
        students.add(new Student("Aman", 65));
        students.add(new Student("Rohit", 28));

        for (Student student : students) {
            System.out.println(
                    student.name + " - " + student.getGrade(student.marks)
            );
        }
    }
}
