package org.foundation.Task7;

public class Task7 {
    static class Course{
        String courseName;
        int courseDuration;

        public Course(String courseName,int courseDuration){
            this.courseName=courseName;
            this.courseDuration=courseDuration;
        }
    }
    public static void main(String[] args) {
        Course course = new Course("Spring Boot", 6);
        System.out.println("Course name: "+course.courseName);
        System.out.println("Course Duration: "+course.courseDuration+" Months");
    }
}
