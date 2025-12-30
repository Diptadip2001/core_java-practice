package com.mycode;

import java.util.Arrays;

public class SumOfInteger {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Object obj[]= {10,"abc",45.90,20,'A',false,67.89};
		Arrays.stream(obj).filter(i->i instanceof String).forEach(i->System.out.println((String)i));
		
		int arr1[]= {10,20,30,40,50};
//		int[] arr2=new int[arr1.length];
//		int index=0;
//		for(int i=arr1.length-1;i>=0;i--) {
//			arr2[index++]=arr1[i];
//		}
		int i=0;
		int end=arr1.length-1;
		while(i<end) {
			int temp=arr1[i];
			arr1[i]=arr1[end];
			arr1[end]=temp;
			i++;
			end--;
		}
		System.out.println(Arrays.toString(arr1));
	}
	

}
//Write a program to check the array is ascending order or not and descending order or not
