package com.jspider.exception;

class Calculator{
	static void addition(int a,int b) {
		int sum=a+b;
		if(sum%5==0) {
			throw new ArithmeticException("/ by 5");
		}
		else {
			System.out.println("Not divisable by 5");
		}
	}
}

public class Program6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Calculator.addition(10, 2);
		}
		catch(ArithmeticException e) {
			e.printStackTrace();
		}

	}

}
