package com.tcs.coding;

import java.util.Arrays;

public class Program4 {
	static int[] sort(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		return arr;
	}
	public static void main(String[] args) {
//		int arr1[]={2,1,0,2,1,0,0,1,2,0};
		int arr1[]= {9,8,7,6,5,4,3,2,1};
		int arr2[]=sort(arr1);
		System.out.println(Arrays.toString(arr2));
		
	}
}
