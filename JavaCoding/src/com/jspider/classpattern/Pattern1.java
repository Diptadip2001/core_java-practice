package com.jspider.classpattern;

public class Pattern1 {
	public static void pattern(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==1||i==n||j==1||j==n&&i>=(n/2)+1||i==n/2+1&&j>n/2+1) {
					System.out.print("* ");
				}
				else {
					System.out.println(" ");
				}
				
			}
			System.out.println();
		}

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=7;
		pattern(n);
		
	}

}
