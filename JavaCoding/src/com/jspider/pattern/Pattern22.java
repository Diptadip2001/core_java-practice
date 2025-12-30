package com.jspider.pattern;

public class Pattern22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {
			for(int j=i;j<5;j++) {
				System.out.printf("%3s"," ");
			}
			for(int j=1;j<=i;j++) {
				System.out.printf("%3d",j);
			}
			System.out.println();
		}

	}

}
