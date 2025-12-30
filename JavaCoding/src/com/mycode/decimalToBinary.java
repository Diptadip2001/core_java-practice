package com.mycode;

public class decimalToBinary {
	public static int b2d(String s) {
		int ans=0;
		int pow=1;
		for(int i=s.length()-1;i>=0;i--) {
			if(s.charAt(i)=='1') {
				ans+=pow;
			}
			pow*=2;
		}
		return ans;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="1011";
		int a=b2d(s);
		System.out.println(a);
		

	}

}
