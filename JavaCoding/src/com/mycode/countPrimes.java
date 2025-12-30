package com.mycode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class countPrimes {
public static int countprimes(int n) {
	if(n<=1) {
		return 0;
	}
	List<Integer>al=new ArrayList<>(Collections.nCopies(n, 1));
	al.set(0, 0);
	al.set(1, 0);
	for(int i=2;i<Math.sqrt(n);i++) {
		if(al.get(i)==1) {
			for(int j=i*i;j<n;j+=i) {
				al.set(j, 0);
			}
		}
	}
	int count=0;
	for (int i = 2; i < n; i++)
	 { 
	if (al.get(i) == 1)
	 { 
	count++;
	 }
	 } 
	return count;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		System.out.println(countprimes(n));

	}

}
