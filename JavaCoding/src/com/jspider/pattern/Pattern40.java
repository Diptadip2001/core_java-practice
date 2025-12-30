package com.jspider.pattern;

public class Pattern40 {
	public static void patrern40(int n) {
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i-1;j++) {
				System.out.print(" ");
			}
			for(int j=0;j<2*i+1;j++) {
				System.out.print("*");
			}
			
			System.out.println();
		}
		for (int i = n - 1; i >= 1; i--) { 
			for (int j = n; j > i; j--) { 
				System.out.print(" "); 
				} 
			for (int j = 1; j <= (2 * i - 1); j++) 
			{ 
				System.out.print("*");
				}
			System.out.println(); 
			}
		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		patrern40(n);

	}

}
