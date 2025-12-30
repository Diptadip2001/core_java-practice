package com.jspider.pattern;

public class Pattern8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int k=1;
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				System.out.printf("%3d",k++ );//%3d is used for 3 digit space
			}
			System.out.println();
		}

	}

}
