package com.jspider.pattern;

public class Pattern43 {
	static void pattern43(int n) {
		for(int row=1;row<=2*n-1;row++) {
			int totalrow=row>n?2*n-row:row;
			int noOfSpaces=n-totalrow;
			for(int s=1;s<=noOfSpaces;s++) {
				System.out.print(" ");
			}
			for(int col=1;col<=totalrow-1;col++) {
				System.out.print(col);
			}
			for(int col=totalrow;col>=1;col--) {
				System.out.print(col);
			}
			System.out.println();
	}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		pattern43(n);

	}

}
