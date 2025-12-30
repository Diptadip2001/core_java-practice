package com.jspider.classpattern;

public class Pattern6 {
	static void pattern(int n) {
		for(int row=1;row<=2*n-1;row++) {
			int rowspan=row>=n?row-n+1:n-row+1;
			int spaces=n-rowspan;
			for(int space=spaces;space>=1;space--) {
				System.out.print(" ");
			}
			for(int col=1;col<=2*rowspan-1;col++) {
				System.out.print(col);
			}
			System.out.println();
			
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pattern(5);

	}

}
