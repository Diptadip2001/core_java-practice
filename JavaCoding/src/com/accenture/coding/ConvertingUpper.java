package com.accenture.coding;

import java.util.Scanner;

public class ConvertingUpper {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);



        // Prompt the user to enter a character
        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);
        char ch1='\0';
        if(Character.isLowerCase(ch)) {
        // Convert the character to uppercase
        ch1 = Character.toUpperCase(ch);
        }
        else {
        	ch1=Character.toLowerCase(ch);
        }
        // Print the result
        System.out.println("Uppercase character: " + ch1);

        // Close the scanner
        sc.close();
    }
}
