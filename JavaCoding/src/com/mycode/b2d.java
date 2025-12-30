package com.mycode;

public class b2d {
	public static int binaryTodecimal(int n) {
		int pow=1;
		int ans=0;
		while(n>0) {
			ans=ans+(n%10)*pow;
			n/=10;
			pow*=2;
		}
		return ans;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String n="1011";
		int n=1001;
		System.out.println(binaryTodecimal(n));
//		binaryTodecimal(n);

	}

}
