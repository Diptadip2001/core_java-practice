package com.mycode;

public class MaxProductSubArray {
	public static int maxProduct(int arr[]) {
		int result=arr[0];
		for(int i=0;i<arr.length;i++) {
			int mul=arr[i];
			for(int j=i+1;j<arr.length;j++) {
				result=Math.max(result, mul);
				mul*=arr[j];
			}
			result=Math.max(result, mul);
		}
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,-20,-30,0,70,-80,-20};
		System.out.println(maxProduct(arr));

	}

}
