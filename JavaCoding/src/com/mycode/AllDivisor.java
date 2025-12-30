package com.mycode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AllDivisor {
	public static int[]divisorofnumber(int n){
		List<Integer>al=new ArrayList<>();
		for(int i=1;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				al.add(i);
				if((n/i)!=i) {
					al.add(n/i);
				}
			}
		}
		int arr2[]=new int [al.size()];
		for(int i=0;i<al.size();i++) {
			arr2[i]=al.get(i);
		}
		return arr2;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=36;
		int arr1[]=divisorofnumber(n);
		Arrays.sort(arr1);
		for(int i:arr1) {
			System.out.print(i+" ");
		}

	}

}
