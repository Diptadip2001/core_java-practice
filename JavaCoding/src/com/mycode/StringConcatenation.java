package com.mycode;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringConcatenation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String>arr1=Arrays.asList("Dog","Cat","Cow","Bull");
		List<String>arr2=Arrays.asList("Monkey","Horse","Zebra","Peacock");
		Stream<String>arr3=arr1.stream();
		Stream<String>arr4=arr2.stream();
		List<String>finalList=Stream.concat(arr3, arr4).collect(Collectors.toList());
		System.out.println(finalList);

	}

}
