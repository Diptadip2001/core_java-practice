package com.Test;
import java.util.PriorityQueue;
public class priorityqueue {
public static int  biggest(int arr[],int n) {
	PriorityQueue<Integer>p1=new PriorityQueue<Integer>();
	for(int i:arr) {
		p1.add(i);
		
	
	if(p1.size()>n) {
		p1.poll();
	}
	}
	return p1.peek();
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;
        System.out.println(biggest(nums,k));

	}

}
