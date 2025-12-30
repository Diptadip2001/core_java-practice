package com.mycode;

import java.util.ArrayList;
import java.util.HashMap;

public class NonRepeatingElement {
public static int[] nonrepeating(int arr[]) {
	int count=0;
	HashMap<Integer,Integer>h1=new HashMap<>();
	for(int i:arr) {
		h1.put(i, h1.getOrDefault(i, 0)+1);
	}
	ArrayList<Integer>arr1=new ArrayList<>();
	for(int i:arr) {
		if(h1.get(i)==1) {
			arr1.add(i);
		}
	}
	int []index=new int[arr1.size()];
	for(int i=0;i<arr1.size();i++) {
		index[i]=arr1.get(i);
	}
	return  index;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int nums[] = {1,2,-1,1,3,1};
		int ind[]=nonrepeating(nums);
		for(int i:ind) {
			System.out.print(i+" ");
		}

	}

}
