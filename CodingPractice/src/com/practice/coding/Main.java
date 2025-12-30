package com.practice.coding;

class Diptadip{
    String name;
    Diptadip(String name){
        this.name = name;
    }
    void run(){
        System.out.println(name);
    }
}

public class Main extends Diptadip {
    Main(String name){
        super(name);
        System.out.println("Main method");
        super.run();
    }
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        Main d = new Main("Diptadip");
    }
}
