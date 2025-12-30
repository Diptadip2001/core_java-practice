package com.mycode;

import java.util.Arrays;
import java.util.HashMap;

public class SortElementByRank {
	public static int[] sortByRank(int arr[]) {
		int arr1[]=arr.clone();
		Arrays.sort(arr1);
		HashMap<Integer,Integer>h1=new HashMap<>();
		for(int i=0;i<arr1.length;i++) {
			h1.put(arr1[i], i+1);
		}
		int arr2[]=new int[arr1.length];
		for(int i=0;i<arr1.length;i++) {
			arr2[i]=h1.get(arr[i]);
		}
		return arr2;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {20,15,26,2,98,6};
		int newArr[]=sortByRank(arr);
		for(int i:newArr) {
			System.out.print(i+" ");
		}

	}

}
