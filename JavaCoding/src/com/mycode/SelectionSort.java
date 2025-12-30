package com.mycode;

import java.util.Arrays;

public class SelectionSort {
	public static int[] selectionsort(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			int smallest=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[smallest]>arr[j]) {
					smallest=j;
				}
			}
			int temp=arr[smallest];
			arr[smallest]=arr[i];
			arr[i]=temp;
			
		}
		return arr;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {7,8,3,1,2};
		int arr2[]=selectionsort(arr);
		System.out.println(Arrays.toString(arr2));

	}

}
