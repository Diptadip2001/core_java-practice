package com.jspider.pattern;

public class Pattern26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {
			for(int j=1;j<i;j++) {
				System.out.printf("%3s"," ");
			}
			for(int j=1;j<=5-i+1;j++) {
				System.out.printf("%3s","*");
			}
			System.out.println();
		}

	}

}
