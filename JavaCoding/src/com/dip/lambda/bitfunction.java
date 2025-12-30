package com.dip.lambda;

import java.util.function.BiFunction;

public class bitfunction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BiFunction<Integer,Integer,Integer>add=(a,b)->(a+b);
		System.out.println(add.apply(10, 5));
	}

}
