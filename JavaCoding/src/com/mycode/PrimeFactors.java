package com.mycode;

import java.util.ArrayList;
import java.util.List;

public class PrimeFactors {
	public static int[] primeFactors(int n) {
		List<Integer> al = new ArrayList<>(); 
        for (int i = 2; i <= Math.sqrt(n); i++) 
        { 
            if (n % i == 0) 
        { 
            al.add(i); 
            while (n % i == 0) 
            {
                n /= i; 
                
            } 
            
        } 
            
        }
        if (n != 1) 
        { 
        	al.add(n);
        } 
        int[] arr = new int[al.size()]; 
        for (int i = 0; i < al.size(); i++) 
        { 
            arr[i] = al.get(i); 
            
        } 
        return arr;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=100;
		int arr[]=primeFactors(n);
		for(int i:arr) {
			System.out.print(i+" ");
		}

	}

}
