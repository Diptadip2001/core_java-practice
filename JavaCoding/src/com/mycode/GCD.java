package com.mycode;

public class GCD {
	static int gcf(int a,int b) {
		int gcd=0;
		for(int i=1;i<=a||i<=b;i++) {
			if(a%i==0&&b%i==0) {
				gcd=i;
				
			}
		}
		return gcd;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=625;
		int b=125;
		System.out.println(gcf(a, b));

	}

}
