package com.dip.lambda;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class summarizingint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>al=Arrays.asList(4,3,6,7,8,5,9,12,67,32);
		IntSummaryStatistics al2=al.stream().collect(Collectors.summarizingInt(Integer::intValue));
		System.out.println("sum "+al2.getSum());
		System.out.println("max "+al2.getMax());
		System.out.println("min "+al2.getMin());
		System.out.println("average "+al2.getAverage());
		System.out.println("count "+al2.getCount());
	} 

}
