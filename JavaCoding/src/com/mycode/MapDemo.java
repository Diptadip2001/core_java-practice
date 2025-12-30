package com.mycode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import java.util.stream.Collectors;

public class MapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>arr1=Arrays.asList(2,3,4,5,6,7,8);
//		arr1.stream().map(n->n*3).forEach(System.out::println);
		List<Integer>arr2=new ArrayList<Integer>();
		arr2=arr1.stream().map(n->n*3).collect(Collectors.toList());
		System.out.println(arr2);
		
		
	}

}
