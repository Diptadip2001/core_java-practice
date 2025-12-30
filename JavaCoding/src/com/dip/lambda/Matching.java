package com.dip.lambda;

import java.util.Arrays;
import java.util.List;

public class Matching {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String>list1=Arrays.asList("Java","Spring","Python");
		boolean result=list1.stream().anyMatch(s->s.equals("Java"));
		System.out.println(result);
		List<String>list2=Arrays.asList("Java","Spring","Python");
		boolean result1=list1.stream().allMatch(s->s.equals("Java"));
		System.out.println(result1);
		List<String>list3=Arrays.asList("Java","Spring","Python");
		boolean result2=list1.stream().noneMatch(s->s.equals("Java"));
		System.out.println(result2);

	}

}
