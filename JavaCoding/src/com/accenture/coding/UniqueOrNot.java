package com.accenture.coding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class UniqueOrNot {
	public static int[] isUniqueOrNot(int arr[]) {
		HashMap<Integer,Integer>h1=new HashMap<>();
		for(int i:arr) {
			h1.put(i,h1.getOrDefault(i, 0)+1);
		}
		ArrayList<Integer>al=new ArrayList<>();
		for(Map.Entry<Integer, Integer>e1:h1.entrySet()) {
			if(e1.getValue()==1) {
				al.add(e1.getKey());
			}
		}
		int index[]=new int[al.size()];
		int j=0;
		for(Integer i:al) {
			index[j++]=i;
		}
		return index;
	}
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6};
		int result[]=isUniqueOrNot(arr);
		System.out.println(Arrays.toString(result));
	}

}
