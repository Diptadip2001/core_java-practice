package com.tcs.coding;

public class Program5 {
	static int progarm(int arr1[],int arr2[]) {
		int sum=0;
		int max=Integer.MIN_VALUE;
		for(int i=0;i<arr1.length&&i<arr2.length;i++) {
			sum+=arr1[i]-arr2[i];
			if(max<sum)
				max=sum;
		}
		return max;
	}
	public static void main(String[] args) {
		int arr1[]= {7,0,5,1,3};
		int arr2[]= {1,2,1,3,4};
		System.out.println(progarm(arr1, arr2));
	}

}
