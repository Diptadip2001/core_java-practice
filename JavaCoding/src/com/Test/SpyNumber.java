package com.Test;

public class SpyNumber {
public static boolean isSpy(int n) {
	int prod=1;
	int sum=0;
	int temp=n;
	while(temp>0) {
		int rem=temp%10;
		prod*=rem;
		sum+=rem;
		temp/=10;
	}
	if(sum==prod) {
		return true;
	}
	return false;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=22;
		System.out.println(isSpy(n));

	}

}
