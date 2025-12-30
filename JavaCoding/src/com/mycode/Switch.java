package com.mycode;

import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the character");
		char ch=sc.next().charAt(0);
		switch (ch) {
		case 'A': 
			System.out.println("FCD");
			break;
		case 'B': 
			System.out.println("First Class");
			break;
		case 'C': 
			System.out.println("Second Class");
			break;
		case 'D':
			System.out.println("Just passed");
			break;
		case 'E': 
			System.out.println("Get Last");
			break;
		default:
			System.out.println("Enter the valid character");
			throw new IllegalArgumentException("Unexpected value: " + ch);
		}

	}

}
