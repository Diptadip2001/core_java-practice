package com.mycode;

public class missingNumber {
	public static int missing(int arr[]) {
		int num=arr.length;
//		for(int i=0;i<arr.length;i++) {
//			num^=i^arr[i];
//		}
		int n=arr.length;
		int sum=0;
		for(int a:arr) {
			sum+=a;
		}
		return ((n*(n+1)/2)-sum);
//		return num;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {0,1,2,3,4,6,7,8,9};
		System.out.println(missing(arr));

	}

}
