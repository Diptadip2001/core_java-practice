package com.mycode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class QuickMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>list1=Arrays.asList(5,6,3,4,2,7,8,9);
		List<String>list3=Arrays.asList("John","Diptadip","Diya","Ashish");
		List<Integer>list2=list1.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		List<String>list4=list3.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(list2);
		System.out.println(list4);
		Set<String>set1=new HashSet<String>();
		set1.add("One Apple");
		set1.add("Two Banana");
		set1.add("One Cucumber");
		set1.add("One Potato");
		set1.add("One Onion");
		Boolean result1=set1.stream().allMatch(value->value.startsWith("One"));
		System.out.println(result1);
		Boolean result2=set1.stream().anyMatch(value->value.startsWith("One"));
		System.out.println(result2);
		Boolean result3=set1.stream().noneMatch(value->value.startsWith("One"));
		System.out.println(result3);
		List<String>arr1=Arrays.asList("One","Two","Three","Four","Five");
		Optional<String>hi=arr1.stream().findAny();
		System.out.println(hi.get());
		Optional<String>arr3=arr1.stream().findFirst();
		System.out.println(arr3.get());
	}

}
