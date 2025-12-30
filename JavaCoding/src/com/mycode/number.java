package com.mycode;

import java.util.HashMap;
import java.util.Scanner;

public class number {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		HashMap<Integer,String>h1=new HashMap<>();
		h1.put(9, "Fizz");
		h1.put(10, "Buzz");
		h1.put(12, "FizzBuzz");
		h1.put(15, "Buzz");
		h1.put(20, "Fizz");
		h1.put(21, "Fizz");
		h1.put(25, "Buzz");
		h1.put(30, "FizzBuzz");
		System.out.println("Enter the number");
		int n=sc.nextInt();
		if(h1.containsKey(n)) {
		System.out.println(h1.get(n));
		}
		else {
			System.out.println("Etc");
		}
	}

}
