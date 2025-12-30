package com.mycode;

public class OddEven1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1[]= {4,6,8,3,2,5,9,1};
		int a=2;
		float b=2.0f;
		for(int i:num1) {
			if(((i/2))!=(double)i/2) {
				System.out.print("Odd"+" ");
			}
			else {
				System.out.print("Even"+" ");
			}
		}

		

	}

}
