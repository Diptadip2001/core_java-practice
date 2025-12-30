package com.jspider.sort;

public class MainClass6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Program starts");
		SampleThread st=new SampleThread();
		Thread th=new Thread(st);
		th.start();
		for(int a=1;a<=5;a++) {
			System.out.println("Main thread");
		}
		System.out.println("Program ends");

	}

}
