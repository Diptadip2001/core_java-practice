package com.accenture.coding;

import java.util.Arrays;

public class Program3 {
	public static int[] oldest(int arr[]) {
		if(arr.length==0) {
			return new int[] {0,-1};
		}
		int avg=0;
		int sum=0;
		for(int i:arr) {
			sum+=i;
		}
		
		avg=sum/arr.length;
		return new int[] {sum,avg};
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1001, 1002, 999, 1003};
		int arr1[]=oldest(arr);
		System.out.println(arr1[0]+" "+arr1[1]);
		System.out.println(Arrays.toString(arr1));

	}

}
