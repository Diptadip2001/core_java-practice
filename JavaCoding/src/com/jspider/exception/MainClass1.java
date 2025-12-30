package com.jspider.exception;

public class MainClass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Program Starts");
		try {
			System.out.println(10/0);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Divide by zero");//Risky code
		}
		System.out.println("Program ends");
	}

}
