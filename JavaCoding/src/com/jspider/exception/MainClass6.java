package com.jspider.exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainClass6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value");
		try {
			int val=sc.nextInt();
			System.out.println("value: "+val);
		}
		catch(InputMismatchException e) {
			System.out.println("Invalid Input Entered");
		}
		finally {
			sc.close();
			System.out.println("Scanner closed");
		}

	}

}
