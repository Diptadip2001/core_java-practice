package com.dip.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class predicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>al=Arrays.asList(4,3,6,3,7,8,9,1);
		Predicate<Integer>isEven=n->n%2==0;
		List<Integer>al3=al.stream().filter(isEven).collect(Collectors.toList());
		al3.forEach(n->System.out.print(n+" "));

	}

}
