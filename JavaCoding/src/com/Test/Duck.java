package com.Test;

public class Duck {
	public static boolean isDuck(int n) {
		
		int temp=n;
		while(temp>0) {
			int rem=temp%10;
			if(rem==0) {
				return true;
				
			}
			temp=temp/10;
			
			
		}
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=3706;
		System.out.println(isDuck(n));
		

	}

}
