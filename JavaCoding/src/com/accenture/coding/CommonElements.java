package com.accenture.coding;

import java.util.HashSet;
import java.util.Set;

public class CommonElements {
	public static void common(String str1[],String str2[]) {
		Set<String>set1=new HashSet<>();
		Set<String>set2=new HashSet<>();
		for(String i:str1) {
			set1.add(i);
		}
		for(String i:str2) {
			if(set1.contains(i)) {
			set2.add(i);
			}
		}
		for(String i:set2) {
			System.out.println(i+" ");
		}
		
		
	}
	public static void main(String[] args) {
		 String[] arr1
	        = { "Article", "in", "Geeks", "for", "Geeks" };

	    // create Array 2
	    String[] arr2 = { "Geeks", "for", "Geeks" };
	    common(arr1, arr2);
	}
}
