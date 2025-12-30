package com.practice.coding;

public class ArithmaticException {
	static void num(int num) throws CustomException2{
		if(num%2==0&&num%5==0) {
			throw new CustomException2("Number divisabvle by 2 and 5");
		}
		else {
			System.out.println("Divisable by the current number");
		}
	}

}
