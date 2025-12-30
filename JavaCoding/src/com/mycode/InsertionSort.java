package com.mycode;

import java.util.Arrays;

public class InsertionSort {
	public static int[] insertionsort(int arr[]) {
		for(int i=1;i<arr.length;i++) {
			int current=arr[i];
			int j=i-1;
			while(j>=0&&arr[j]>current) {
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=current;
		}
		return arr;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {7,8,3,1,2};
		int arr1[]=insertionsort(arr);
		System.out.println(Arrays.toString(arr1));

	}

}
