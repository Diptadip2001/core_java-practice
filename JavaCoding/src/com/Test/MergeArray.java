package com.Test;

public class MergeArray {
	public static int[] merge(int arr1[],int arr2[]) {
		int arr3[]=new int[arr1.length+arr2.length];
		int i=0,j=0,k=0;
		
		while (i < arr1.length && j < arr2.length) 
		{
			arr3[k++] = arr1[i++]; 
			arr3[k++] = arr2[j++]; 
		}
		while(i<arr1.length) {
			arr3[k++]=arr1[i++];
		}
		while(j<arr2.length) {
			arr3[k++]=arr2[j++];
		}
		return arr3;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1 = {1, 3, 5, 7}; 
		int[] arr2 = {2, 4, 6, 8, 10, 12}; 
		int[] mergedArray = merge(arr1, arr2); 
		
		
		
		for (int num : mergedArray)
		{
			System.out.print(num + " "); 
	}
		

	}

}
