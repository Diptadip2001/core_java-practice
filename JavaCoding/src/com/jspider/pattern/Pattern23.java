package com.jspider.pattern;

public class Pattern23 {
	public static void main(String[]args) {
	for(int i=1;i<=5;i++) {
		for(int j=i;j<5;j++) {
			System.out.printf("%3s"," ");
		}
		for(int j=i;j>=1;j--) {
			System.out.printf("%3d",j);
		}
		System.out.println();
	}
}
}
