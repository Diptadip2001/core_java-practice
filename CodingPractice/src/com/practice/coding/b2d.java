package com.practice.coding;

public class b2d {
	public static int binarytodecimal(String str) {
		int pow=1;
		int ans=0;
		for(int i=str.length()-1;i>=0;i--) {
			if(str.charAt(i)=='1') {
				ans+=pow;
			}
			pow*=2;
		}
		return ans;
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="1011";
		System.out.println(binarytodecimal(str));

	}

}
