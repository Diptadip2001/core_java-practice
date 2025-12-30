package com.jspider.pattern;

public class Pattern24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch='A';
		for(int i=1;i<=5;i++) {
			for(int j=i;j<5;j++) {
				System.out.printf("%3s"," ");
			}
//			for(int j=1;j<=i;j++) {
//				System.out.printf("%3s",(char)(ch+j-1));
//			}
			for(int j=i;j>=1;j--) {
				System.out.printf("%3s",(char)(ch+j-1));
			}
			System.out.println();
		}

	}

}
