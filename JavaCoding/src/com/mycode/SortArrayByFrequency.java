package com.mycode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class SortArrayByFrequency {
	public static int[] sortByFrequency(int arr[])
	{
		HashMap<Integer,Integer>h1=new HashMap<>();
		for(int i=0;i<arr.length;i++) {
			h1.put(arr[i],h1.getOrDefault(arr[i], 0)+1);
		}
		List<Integer>list1=new ArrayList<>();
		for(int i:arr) {
			list1.add(i);
		}
		Collections.sort(list1,(a,b)->{
			int sort1=h1.get(a);
			int sort2=h1.get(b);
			if(sort1==sort2) {
				return a-b;
			}
			else {
				return sort2-sort1;
			}
		});
		int arr3[]=new int[list1.size()];
		for(int i=0;i<arr3.length;i++) {
			arr3[i]=list1.get(i);
		}
		return  arr3;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array = {1,2,3,2,4,3,1,2};

        // Sort array by frequency
        int[] sortedArray = sortByFrequency(array);

        // Print the sorted array
        for (int num : sortedArray) {
            System.out.print(num + " ");
        }

	}

}
