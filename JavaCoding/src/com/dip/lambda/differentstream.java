package com.dip.lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class differentstream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>numbers=Arrays.asList(1,5,3,6,7,8,3,6,8,3);
		Set<Integer>set2=new HashSet<>(numbers);
		List<Integer>number1=new ArrayList<>(set2);
		List<Integer>al4=number1.stream().filter(n->n%2==0).collect(Collectors.toList());
		al4.forEach(System.out::println);
		List<String>lower=Arrays.asList("Java","Python");
		lower.stream().map(message->message.toLowerCase()).forEach(System.out::println);
		List<Integer>number4=Arrays.asList(1,5,3,6,7,8,3,6,8,3);
		number4.stream().distinct().filter(n->n%2==0).forEach(System.out::println);
		List<String>list1=Arrays.asList("Java","Python","JavaScript");
		list1.stream().sorted().forEach(System.out::println);
		List<Integer>number5=Arrays.asList(1,5,3,6,7,8,3,6,8,3);
		int b=(int) number5.stream().distinct().count();
		System.out.println(b);
		

	}

}
