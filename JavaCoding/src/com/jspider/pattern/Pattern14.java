package com.jspider.pattern;

public class Pattern14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int k=1;
//		for(int i=1;i<=5;i++) {
//			for(int j=0;j<i;j++) {
//				
//				System.out.printf("%4d",(i-j));
//			}
//			System.out.println();
//		}
		for(int i=1;i<=5;i++) {
			for(int j=i;j>=1;j--) {
				System.out.printf("%4d",j);
			}
			System.out.println();
		}

	}

}
