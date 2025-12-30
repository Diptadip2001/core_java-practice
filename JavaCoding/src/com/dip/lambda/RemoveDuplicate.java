package com.dip.lambda;

import java.util.stream.Collectors;

public class RemoveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello";
		String str1=str.chars().distinct().mapToObj(c->String.valueOf((char)c)).collect(Collectors.joining());
		System.out.println(str1);
	}

}
