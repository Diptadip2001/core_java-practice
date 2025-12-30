package com.mycode;

public class RotateElement {
	public static int[] rotate(int arr[],int k) {
		int arr1[]=new int[arr.length];
		int index=0;
		for(int i=k;i<arr.length;i++) {
			arr1[index++]=arr[i];
		}
		for(int i=0;i<k;i++) {
			arr1[index++]=arr[i];
		}
		return arr1;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]={1,2,3,4,5};
		int k=2;
		int arr1[]=rotate(arr, k);
		for(int i:arr1) {
		System.out.print(i+" ");
		}
	}

}
