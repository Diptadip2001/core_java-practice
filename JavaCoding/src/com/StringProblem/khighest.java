package com.StringProblem;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map.Entry;

public class khighest {
	public static void khighest(int arr[],int k) {
		HashMap<Integer,Integer>h1=new HashMap<>();
		int arr1[]=arr.clone();
		Arrays.sort(arr1);
		for(int i=arr1.length-1;i>=0;i--) {
			h1.put(arr1[i], i+1);
		}
		for(Entry<Integer, Integer> e1:h1.entrySet()) {
			if(e1.getValue()==arr.length-k+1) {
				System.out.println(e1.getKey());
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {3, 2, 1, 5, 6, 4, 8};
        int k = 2;
        khighest(nums, k);

	}

}
