package com.jspider.pattern;

public class Pattern11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		for(int i=1;i<=5;i++) {
//			for(int j=1;j<=5;j++) {
//					if(i%2==1)
//					System.out.printf("%3d",j%2);
//					else
//						System.out.printf("%3d",((j+1)%2));
//				
//			}
//			System.out.println();
//		}
			
			for(int i=0;i<5;i++) {
				for(int j=1;j<=5;j++) {
					System.out.printf("%3d",((i+j)%2));
//					a++;
				}
				System.out.println();
			}

	}

}
