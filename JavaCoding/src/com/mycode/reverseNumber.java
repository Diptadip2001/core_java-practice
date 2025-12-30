package com.mycode;

public class reverseNumber {
	public static int reverse(int num) {
		int ans=0;
		while(num!=0) {
//			num/=10;
			ans=ans*10+num%10;
			num=num/10;
		}
		
		return ans;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=322;
		System.out.println(reverse(n));

	}

}
