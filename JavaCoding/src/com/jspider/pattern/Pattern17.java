package com.jspider.pattern;

public class Pattern17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch='A';
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(((char)((ch+j)-1))+" ");
			}
			System.out.println();
		}


	}

}
