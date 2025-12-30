package com.mycode;

public class SumofTwoIntegerString {
	public static int sum(String s1,String s2) {
		int n1=Integer.parseInt(s1);
		int n2=Integer.parseInt(s2);
		int sum=0;
		sum=n1+n2;
		return sum;
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="999";
		String s2="1";
		System.out.println(sum(s1, s2));
		
	}

}
