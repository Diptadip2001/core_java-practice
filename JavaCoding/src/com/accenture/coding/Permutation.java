package com.accenture.coding;

import java.util.ArrayList;

public class Permutation {
	public static ArrayList<String> permutation(String p,String up){
		ArrayList<String>al=new ArrayList<>();
		if(up.length()==0) {
			al.add(p);
			return al;
		}
		char ch=up.charAt(0);
		for(int i=0;i<=p.length();i++) {
			String f=p.substring(0,i);
			String t=p.substring(i, p.length());
			al.addAll(permutation(f+ch+t,up.substring(1)));
		}
		return al;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String>al=permutation("", "abc");
		System.out.println(al);

	}

}
