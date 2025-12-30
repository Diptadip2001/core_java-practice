package com.jspider.pattern;

import java.util.Collections;

public class Pattern10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		        for (int i = 5; i >= 1; i--) {
		            System.out.println(String.join(" ", Collections.nCopies(5, String.valueOf(i))));
		        }
	

//		for(int i=5;i>=1;i--) {
//			for(int j=1;j<=5;j++) {
//				System.out.print(i+" ");
//			}
//			System.out.println();
//		}

	}

}
