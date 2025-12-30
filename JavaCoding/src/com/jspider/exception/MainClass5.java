package com.jspider.exception;

public class MainClass5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println("try starts");
			System.out.println(10/0);
			System.out.println("try ends");
		}
//		catch (ArithmeticException e) {
//			// TODO: handle exception
//			System.out.println("Divide by zero");
//		}
		finally {
			System.out.println("Executing finally block");
		}
	}

}
