package org.foundation.Task9;

import java.util.HashMap;
import java.util.Map;

public class Task9 {

    public static void main(String[] args) {

        Map<String, Object> userProfile = new HashMap<>();

        userProfile.put("name", "Shivam Pandey");
        userProfile.put("age", 20);
        userProfile.put("favoriteSubject", "Java");

        System.out.println("Name: " + userProfile.get("name"));
        System.out.println("Age: " + userProfile.get("age"));
        System.out.println("Favorite Subject: " + userProfile.get("favoriteSubject"));
    }
}