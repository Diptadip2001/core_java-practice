package com.mycode;


import java.util.Collections;
import java.util.PriorityQueue;

public class kthsmallest {
	public static int ksmallest(int arr[],int k) {
		PriorityQueue<Integer>pq=new PriorityQueue<Integer>(Collections.reverseOrder());
		for(int num:arr) {
			pq.add(num);
			if(pq.size()>k) {
				pq.poll();
			}
		}
		return pq.peek();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {7, 10, 4, 3, 20, 15};
		int k = 3;
		System.out.println(ksmallest(nums,k));

	}

}
