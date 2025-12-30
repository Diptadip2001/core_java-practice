package com.mycode;

import java.util.HashSet;

public class RemoveDupliactesFromSorted {
	public static int[] removeDupliactes(int arr[]) {
		HashSet<Integer>h1=new HashSet<>();
		int index=0;
		for(int i:arr) {
			h1.add(i);
		}
		int arr2[]=new int[h1.size()];
		for(int i:h1) {
		arr2[index++]=i;
		}
		return arr2;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,1,1,2,2,3,4,5,6,6};
		int arr2[]=removeDupliactes(arr);
		for(int i:arr2) {
			System.out.print(i+" ");
		}

	}

}
