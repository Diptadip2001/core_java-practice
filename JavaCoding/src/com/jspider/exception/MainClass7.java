package com.jspider.exception;

public class MainClass7 {
	static void test() {
		System.out.println("Program Starts");
		System.out.println(10/0);
		System.out.println("Test Ends");
	}
	static void disp() {
		System.out.println("disp starts");
		test();
		System.out.println("disp ends");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main starts");
		disp();
		System.out.println("main ends");

	}

}
