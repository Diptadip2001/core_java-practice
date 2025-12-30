package com.jspider.pattern;

public class Pattern35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				if(j==1||j==5||(i==j)&&(i<4)||(i+j==6)&&i<4) {
					System.out.printf("%3s","*");
				}
				else {
					System.out.printf("%3s"," ");
				}
			}
			System.out.println();
		}

	}

}
