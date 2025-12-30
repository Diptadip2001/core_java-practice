package com.mycode;

import java.util.Arrays;
import java.util.List;

class Student {
    private String name;
    private int score;

    // Constructor
    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // Getter and Setter for Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for Score
    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}

public class Demo1 {
    public static void main(String[] args) {
        // Initialize list of students
        List<Student> students = Arrays.asList(
                new Student("Diptadip", 82),
                new Student("Diya", 42),
                new Student("Ashish", 82),
                new Student("Nirav", 52)
        );

        // Stream operation to filter and limit results                                                                            
        students.stream()
                .filter(student -> student.getScore() >= 80).parallel() // Filter students with score >= 80
                .limit(3) // Limit to 3 results
                .forEach(student -> 
                    System.out.println(student.getName() + " " + student.getScore())
                ); // Print each student's name and score
    }
}
