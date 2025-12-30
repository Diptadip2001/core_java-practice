package com.mycode;

import java.util.PriorityQueue;

public class kthlargest {
	public static int klargest(int arr[],int k) {
		PriorityQueue<Integer>pq=new PriorityQueue<Integer>();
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
		int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;

        int kthLargest = klargest(nums, k);
        System.out.println(kthLargest);

	}

}
