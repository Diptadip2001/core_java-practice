package com.practice.coding;

import java.util.ArrayList;
import java.util.List;

public class Permutation {
	public static List<String>permutaion(String p,String up){
		ArrayList<String>al=new ArrayList<>();
		if(up.length()==0) {
			al.add(p);
			return al;
		}
		char ch=up.charAt(0);
		for(int i=0;i<=p.length();i++) {
			String f=p.substring(0, i);
			String l=p.substring(i, p.length());
			al.addAll(permutaion(f+ch+l, up.substring(1)));
		}
		return al;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String>b=(ArrayList<String>) permutaion("", "abc");
		System.out.println(b);

	}

}
