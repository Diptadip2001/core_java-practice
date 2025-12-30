package com.mycode;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class commonElements {
	public static void findCommon(String arr1[],String arr2[]) {
		Set<String> set1=new HashSet<>();
		for(int i=0;i<arr1.length;i++) {
			for(int j=0;j<arr2.length;j++) {
				if(arr1[i].equals(arr2[j])) {
				set1.add(arr1[i]);
				break;
			}
		}
	}
		for(String i:set1) {
			System.out.println(i+" ");
		
	}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String[] arr1
        = { "Article", "in", "Geeks", "for", "Geeks" };

    // create Array 2
    String[] arr2 = { "Geeks", "for", "Geeks" };
    
    // print Array 1
    System.out.println("Array 1: "
                       + Arrays.toString(arr1));

    // print Array 2
    System.out.println("Array 2: "
                       + Arrays.toString(arr2));

    System.out.println("Common Elements: ");

    findCommon(arr1, arr2);

	}

}
