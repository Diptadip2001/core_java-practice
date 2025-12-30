package com.accenture.coding;

public class MaximumProductSum {
	public static int maximumProduct(int p1,int p2) {
		int max=Integer.MIN_VALUE;
		for(int i=p1;i<=p2;i++) {
			if(i>max) {
				max=i;
			}
		}
		return max;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=maximumProduct(1, 3);
		int b=maximumProduct(-2, 6);
		System.out.println(a*b);

	}

}
