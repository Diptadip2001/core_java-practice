package com.mycode;

import java.util.Stack;

public class GreaterElements {
	public static int greaterElementCount(int arr[],int n) {
		 n=arr.length;
		int count=0;
		Stack<Integer>st1=new Stack<>();
		for(int i=0;i<arr.length;i++) {
		if(st1.isEmpty()||arr[i]>st1.peek()) {
			count++;
			
		}
		st1.push(arr[i]);
	}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {7,4,8,2,9};
		int n=arr.length;
		System.out.println(greaterElementCount(arr, n));

	}

}
