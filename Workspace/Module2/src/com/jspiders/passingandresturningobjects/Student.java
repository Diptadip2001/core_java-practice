package com.jspiders.passingandresturningobjects;

import java.util.Scanner;


class Demo1 {
    int yop; 
    double cgpa;

    Demo1(int yop, double cgpa) {
        this.yop = yop;
        this.cgpa = cgpa;
    }
}


class Student1 {
    
    static void displayStudentDetails(Demo1 s) {
        if (s != null) {
            System.out.println("Year of Passing: " + s.yop);
            System.out.println("CGPA: " + s.cgpa);
        }
    }


    static Demo1 createStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter passing year:");
        int yop = sc.nextInt();
        System.out.println("Enter CGPA:");
        double cgpa = sc.nextDouble();
        Demo1 d1=new Demo1(yop,cgpa);
        return d1;
    }
}


public class Student {
    public static void main(String[] args) {
        Demo1 s1 = Student1.createStudent(); 
        Student1.displayStudentDetails(s1); 
    }
}
