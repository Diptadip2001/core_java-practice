package com.accenture.coding;

import java.util.Arrays;

public class Test3 {
	public static int[] swap(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			if(i%2==0) {
			if(arr[i]>arr[i+1]) {
				int temp=arr[i];
				arr[i]=arr[i+1];
				arr[i+1]=temp;
			}
		}
			else {
				if(arr[i]<arr[i+1]) {
				int temp=arr[i];
				arr[i]=arr[i+1];
				arr[i+1]=temp;
			}
			}
		}
		return arr;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr1[]= {4,3,7,8,6,2,1};
		int arr2[]=swap(arr1);
		System.out.println(Arrays.toString(arr2));

	}

}
