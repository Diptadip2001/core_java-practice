package com.mycode;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TerminalMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String>arr1=Arrays.asList("Bus","Car","Bus","Ambulance","Car");
		List<Integer>arr3=Arrays.asList(9,8,7,6,5,4,3,2,1);
//		arr1.stream().distinct().forEach(System.out::println);
		List<String>arr8=arr1.stream().limit(4).collect(Collectors.toList());
		long count=arr1.stream().limit(4).count();
		List<String>arr2=arr1.stream().limit(3).collect(Collectors.toList());
		Optional<Integer> b=arr3.stream().min((a,c)->a.compareTo(c));
		Optional<Integer> d=arr3.stream().max((a,c)->a.compareTo(c));
		Optional<Integer>e=arr3.stream().reduce((a,c)->a+c);
		Object arr[]=arr1.stream().toArray();
		System.out.println(count);
		System.out.println(arr2);
		System.out.println(b.get());
		System.out.println(d.get());
		System.out.println(e.get());
		System.out.println(arr8);
		for(Object v:arr) {
			System.out.print(v+" ");
		}

	}

}
