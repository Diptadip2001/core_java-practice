package com.jspider.LearningArrays;

public class MainClass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Method started");
		Pen p1[]=new Pen[5];
		p1[0]=new Pen();
		p1[3]=new Pen();
		System.out.println("Arrays elements");
		for(int i=0;i<=4;i++) {
			System.out.println(p1[i]);
		}
		System.out.println("Main method started");

	}

}
