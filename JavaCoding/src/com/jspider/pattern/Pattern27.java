package com.jspider.pattern;

public class Pattern27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch='A';
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				if(i%2==1) {
					System.out.printf("%3d",j);
				}
				else {
					System.out.printf("%3s",(char)(ch+j-1));
				}
			}
			System.out.println();
		}

	}

}
