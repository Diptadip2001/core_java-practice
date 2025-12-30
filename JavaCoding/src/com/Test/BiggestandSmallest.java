package com.Test;

import java.util.Arrays;
import java.util.HashSet;

public class BiggestandSmallest {
	public static void removeDuplicates(int arr[],int n,int x) {
		HashSet<Integer>h1=new HashSet<>();
		for(int i:arr) {
			h1.add(i);
		}
		int arr2[]=new int[h1.size()];
		int index=0;
		for(int i:h1) {
			arr2[index++]=i;
		}
		Arrays.sort(arr2);
		System.out.println(arr2[arr2.length-n]);
		System.out.println(arr2[x-1]);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
		
		int arr[]= {40,10,40,30,30,60,60,20,20,10,20};
		removeDuplicates(arr, 2, 3);
		

	}

}
