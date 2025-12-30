package com.mycode;

import java.util.ArrayList;

public class Heterogeneous {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList al=new ArrayList();
		al.add(25);
		al.add("abc");
		al.add(10.05);
		al.add('A');
		al.add(50);
		for(Object o:al) {
			if(o instanceof Integer) {
				System.out.println(o+" ");
			}
		}

	}

}
