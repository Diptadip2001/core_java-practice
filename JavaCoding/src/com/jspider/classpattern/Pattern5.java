package com.jspider.classpattern;

public class Pattern5 {
	static void Pattern(int n) {
		for(int row=1;row<=2*n-1;row++) {
			int rowspan=row>n?2*n-row:row;
			int spaces=n-rowspan;
			for(int space=1;space<=spaces;space++) {
				System.out.print(" ");
			}
			for(int col=1;col<=rowspan;col++) {
				System.out.print(col);
				
			}
			for(int col=rowspan-1;col>=1;col--) {
				System.out.print(col);
				
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		Pattern(n);
		

	}

}
