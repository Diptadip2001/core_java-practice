package com.tcs.coding;

import java.util.Arrays;

public class Program3 {
	static int[]prorgram3(int arr[],int n){
		 n=arr.length;
		 for(int i=0;i<n-1;i++) {
			 for(int j=i+1;j<n;j++) {
				 if(arr[i]==arr[j]) {
					 arr[i]=arr[i]+1;
				 }
			 }
			 
		 }
		
		 return arr;
		
	}
	public static void main(String[] args) {
		int n=3;
		int arr1[]= {2,2,4};
		int arr2[]=prorgram3(arr1, n);
		System.out.println(Arrays.toString(arr2));
	}
	
}
