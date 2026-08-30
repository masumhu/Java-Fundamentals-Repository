package org.foundation.Task8;

import java.util.ArrayList;
import java.util.List;
public class Task8 {
    public static void main(String[] args) {
        List<String> course=new ArrayList<>();

        course.add("java");
        course.add("Spring Core");
        course.add("Spring Boot");
        course.add("Data base");

        for(String s: course){
            System.out.println(s);
        }
    }
}
