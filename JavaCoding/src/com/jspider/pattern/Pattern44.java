package com.jspider.pattern;

public class Pattern44 {
	static void pattern44(int n) {
		char ch='A';
	for(int row=1;row<=2*n-1;row++) {
		int totalrow=row<=n?n-row+1:row-n+1;
		int noOfSpaces=n-totalrow;
		for(int s=noOfSpaces;s>=1;s--) {
			System.out.print(" ");
		}
//		for(int col=1;col>=1;col--) {
//			System.out.print("*");
//		}
		for(int col=1;col<=2*totalrow-1;col++) {
			System.out.print((char)(ch+col-1));
		}
		System.out.println();
	}
	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
	pattern44(n);
		

	}

}
