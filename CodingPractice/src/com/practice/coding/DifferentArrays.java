package com.practice.coding;

public class DifferentArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Object o1[]= {"Diptadip",10,'a',58.2,40.0f,true};
		for(Object o:o1) {
			if(o instanceof Float)
			System.out.println(o);
		}
		double b=10;
		System.out.println(b);

	}

}
