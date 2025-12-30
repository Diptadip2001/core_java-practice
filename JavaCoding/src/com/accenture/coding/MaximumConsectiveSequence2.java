package com.accenture.coding;

import java.util.ArrayList;
import java.util.HashSet;

public class MaximumConsectiveSequence2 {
	public static ArrayList<Integer> maximum(int arr[]){
		ArrayList<Integer>max=new ArrayList<>();
		HashSet<Integer>h1=new HashSet<Integer>();
		for(int num:arr) {
			h1.add(num);
		}
		for(int num:arr) {
			if(!h1.contains(num-1)) {
				int currnum=num;
				ArrayList<Integer>curr=new ArrayList<>();
				while(h1.contains(currnum)) {
					curr.add(currnum);
					currnum++;
				}
				if(curr.size()>max.size()) {
					max=curr;
				}
			}
		}
		return max;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {100,4,1,2,3,6,3};
		ArrayList<Integer>al=maximum(arr);
		System.out.println(al);

	}

}
