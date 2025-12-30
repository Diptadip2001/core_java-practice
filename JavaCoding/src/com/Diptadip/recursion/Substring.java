package com.Diptadip.recursion;

import java.util.ArrayList;
import java.util.List;

public class Substring {
	static List<String> subsequences(String p,String ch) {
		List<String>al=new ArrayList<>();
		if(ch.isEmpty()) {
			al.add(p);
			return al;
		}
		char ch1=ch.charAt(0);
		al.addAll(subsequences(p+ch1,ch.substring(1))) ;
		al.addAll(subsequences(p, ch.substring(1))) ;
		return al;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(subsequences("", "abc"));
		

	}

}
