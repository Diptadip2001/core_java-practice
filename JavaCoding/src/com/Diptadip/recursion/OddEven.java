package com.Diptadip.recursion;

public class OddEven {
	static boolean oddeven(int n) {
		if(n==0) {
			return true;
		}
		else if(n==1) {
			return false;
		}
		return oddeven(n-2);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean result=oddeven(5);
		System.out.println(result==true?"Even":"Odd");

	}

}
