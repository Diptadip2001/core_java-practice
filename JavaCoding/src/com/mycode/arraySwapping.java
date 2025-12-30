package com.mycode;

public class arraySwapping {
	public static int[] arrswap(int arr[],int n,int k) {
		int index=0;
		int farr[]=new int[n];
		for(int i=n-k;i<n;i++) {
			farr[index++]=arr[i];
		}
		for(int i=0;i<n-k;i++) {
			farr[index++]=arr[i];
		}
		return farr;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4,5,6};
		int arr1[]=arrswap(arr, 6, 2);
		for(int i:arr1) {
			System.out.print(i+" ");
		}
		

	}

}
