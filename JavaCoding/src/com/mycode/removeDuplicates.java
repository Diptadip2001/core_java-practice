package com.mycode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class removeDuplicates {
	public static ArrayList<Integer> removeDuplicares(int arr[]){
		Set<Integer>set1=new HashSet<>();
		for(int i:arr) {
			set1.add(i);
	}
	return new ArrayList<>(set1);
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,1,1,2,2,3,4,4,3,3,5};
		System.out.println(removeDuplicares(arr));
		

	}

}
