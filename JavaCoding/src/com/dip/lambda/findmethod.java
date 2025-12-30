package com.dip.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class findmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>numbers=Arrays.asList(2,4,6,8,3,5);
		Optional<Integer>al=numbers.stream().findAny();
		al.ifPresent(System.out::println);
		Optional<Integer>al2=numbers.stream().findFirst();
		al2.ifPresent(System.out::println);
	}

}
