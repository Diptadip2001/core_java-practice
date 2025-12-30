package com.jspider.pattern;

public class Pattern42 {
	
		static void pattern42(int n) {
			char ch='A';
			for(int row=1;row<=2*n-1;row++) {
				int totalrow=row>n?2*n-row:row;
				int noOfSpaces=n-totalrow;
				for(int s=1;s<=noOfSpaces;s++) {
					System.out.print(" ");
				}
				for(int col=1;col<=2*totalrow-1;col++) {
					System.out.print((char)(ch+col-1));
				}
				System.out.println();
			}
		}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=4;
		pattern42(n);

	}

}
