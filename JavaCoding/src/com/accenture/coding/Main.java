package com.accenture.coding;

class Patient {
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Try programiz.pro");
    }
}

public class Main {
    public static void main(String[] args) {
        Patient obj = new Patient();
        obj = null; // Mark object for garbage collection
        System.gc(); // Suggest garbage collection
    }
}

