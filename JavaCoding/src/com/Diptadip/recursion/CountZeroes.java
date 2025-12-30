package com.Diptadip.recursion;

public class CountZeroes {
	static int countzeroes(int n,int count) {
		if(n==0) {
			return count; 
		}
		if(n%10==0) {
			count++;
		}
		return countzeroes(n/10, count);
	}
	static int noOfzeroes(int n) {
		if(n==0) {
			return 1;
		}
		return countzeroes(n, 0);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=100200;
		System.out.println(noOfzeroes(n));

	}

}
