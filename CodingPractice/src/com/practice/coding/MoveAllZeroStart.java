package com.practice.coding;

import java.util.Arrays;

public class MoveAllZeroStart {
	public static int[] movestart(int arr[]) {
		int arr2[]=new int[arr.length];
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				arr2[j++]=arr[i];
			}
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				arr2[j++]=arr[i];
			}
		}
		return arr2;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {5,4,0,4,0,3,0,6,0};
		System.out.println(Arrays.toString(movestart(arr)));

	}

}
