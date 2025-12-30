package com.mycode;

public class halfPyramid {
	public static void pattern(int n) {
		for(int i=1;i<n-1;i++) {
			System.out.print(" ");
			for(int j=n-1;j>=0;j--) {
				System.out.print("*"+" ");
			}
			System.out.println();
		}
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=4;
		pattern(n);

	}

}
