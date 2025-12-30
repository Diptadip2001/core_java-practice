package com.mycode;

import java.util.HashSet;
import java.util.Set;

public class sumofDuplicates {
	public static int[] sumofduplicate(int arr[]) {
		Set<Integer>duplicate=new HashSet<Integer>();
		Set<Integer>uniquenumber=new HashSet<Integer>();
		for(int num:arr) {
			if(!uniquenumber.add(num)) {
				duplicate.add(num);
			}
		}
		int index=0;
		int num[]=new int[duplicate.size()];
		for(int num1:duplicate) {
			num[index++]=num1;
		}
		return num;
	}
	public static int sum(int arr[]) {
		int sum=0;
		for(int num:arr) {
			sum+=num;
		}
		return sum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] array = {1, 2, 3, 4, 5, 2, 3, 6, 7, 8, 8, 9};
		 int arr1[]=sumofduplicate(array);
		 int n=sum(arr1);
		 System.out.println(n);
		

	}

}
