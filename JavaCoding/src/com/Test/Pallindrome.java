package com.Test;

public class Pallindrome {
	public static boolean isPallindrome(int n) {
		int temp=n;
		int sum=0;
		while(temp>0) {
			int rem=temp%10;
			sum=sum*10+rem;
			temp/=10;
		}
		if(sum==n) {
			return true;
		}
		else {
			return false;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=141;
		boolean result=isPallindrome(n);
		if(result) {
			System.out.println("Pallindrome");
		}
		

	}

}
