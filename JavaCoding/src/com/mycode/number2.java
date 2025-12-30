package com.mycode;

import java.util.Scanner;

public class number2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		if(n%5==0 && n%15!=0 ) {
			System.out.println("BUZZ");
		}
		else if(n%3==0 && n%15!=0) {
			System.out.println("FIZZ");
		}
		else if(n%15==0 ) {
			System.out.println("FIZZBUZZ");
		}
		else {
			System.out.println("ETC.");
		}
	}

}
