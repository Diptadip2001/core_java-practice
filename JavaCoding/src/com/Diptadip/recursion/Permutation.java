package com.Diptadip.recursion;

import java.util.ArrayList;
import java.util.List;

public class Permutation {
	static List<String> permutaion(String p,String up){
		List<String >al=new ArrayList<>();
		if(up.isEmpty()) {
			al.add(p);
			return al;
		}
		char ch=up.charAt(0);
		for(int i=0;i<=p.length();i++) {
			String f=p.substring(0,i);
			String e=p.substring(i,p.length());
			al.addAll(permutaion(f+ch+e,up.substring(1)));
			
		}
		return al;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String>al1=permutaion("", "abc");
		for(String i:al1) {
			System.out.println(i+" ");
		}

	}

}
