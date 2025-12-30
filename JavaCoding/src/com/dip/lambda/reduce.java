package com.dip.lambda;

import java.util.Arrays;
import java.util.List;

public class reduce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>al=Arrays.asList(4,2,6,7,1,8,9);
		int sum=al.stream().reduce(0, (a,b)->a+b);
		System.out.println(sum);

	}

}
