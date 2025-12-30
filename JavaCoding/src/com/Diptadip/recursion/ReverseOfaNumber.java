package com.Diptadip.recursion;

public class ReverseOfaNumber {
//	static int sum=0;
//	static void reverse(int n) {
//		
//		if(n==0) {
//			return ;
//		}
//		int rem=n%10;
//		sum=sum*10+rem;
//		  reverse(n/10);
//	}
	static int reverse(int n,int result) {
		if(n==0) {
			return result;
		}
		 int rem=n%10;
		 result=result*10+rem;
		 return reverse(n/10, result);
	}
	static int reversenumber(int n) {
		if(n%10==n) {
			return n;
		}
		return reverse(n, 0);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5432;
//		reverse(n);
//		System.out.println(sum);
		System.out.println(reversenumber(n));
		
	}

}
