package com.accenture.coding;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class IntersectionArray {
	public static List<Integer>Intersection(int arr1[],int arr2[])
	{
		int i=0;int j=0;
		List<Integer>al=new ArrayList<>();
		
		while(i<arr1.length&&j<arr2.length) {
			if(arr1[i]==arr2[j]) {
				al.add(arr1[i]);
				i++;j++;
			}
			else if(arr1[i]<arr2[j]) {
				i++;
			}
			else {
				j++;
			}
		}
		return al;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int[] arr1 = {1, 2, 2, 3, 4};
	        int[] arr2 = {2, 2, 3, 5};
	        List<Integer> result = Intersection(arr1, arr2);
	        Set<Integer> set1=new HashSet<>();
	        for (int num : result) {
	            set1.add(num);
	        }
	        for(int i:set1) {
	        	System.out.print(i+" ");
	        }

	}

}
