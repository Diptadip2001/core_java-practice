package com.jspider.pattern;

public class Pattern21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {
			for(int j=5-i;j>=1;j--) {
				System.out.printf("%2s"," ");
			}
			for(int j=1;j<=i;j++) {
				System.out.printf("%2d",i);
			}
			System.out.println();
		}

	}

}
