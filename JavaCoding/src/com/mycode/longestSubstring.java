package com.mycode;

import java.util.HashSet;
import java.util.Set;

public class longestSubstring {
	public static int longestSubstring(String str) {
		if(str.length()==0) {
			return 0;
		}
		int maxans=Integer.MIN_VALUE;
		int l=0;
		Set<Character>set1=new HashSet<>();
		for(int r=0;r<str.length();r++) {
			if(set1.contains(str.charAt(r))) {
			while(l<r && set1.contains(str.charAt(r))) {
				set1.remove(str.charAt(l));
				l++;
			}
			}
			maxans=Math.max(maxans, r-l+1);
			set1.add(str.charAt(r));
		}
		return maxans;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "abcabcbb";
	     System.out.println("The length of the longest substring without repeating characters is " + longestSubstring(str));

	}

}
