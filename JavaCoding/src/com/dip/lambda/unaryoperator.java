package com.dip.lambda;

import java.util.function.UnaryOperator;

public class unaryoperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		UnaryOperator<String>reverse=str->new StringBuilder(str).reverse().toString();
		System.out.println(reverse.apply("Hello"));
		UnaryOperator<String>st=message->message.toUpperCase();
		System.out.println(st.apply("Hello"));
		UnaryOperator<Integer>un1=x->x++;
		System.out.println(un1.apply(5));
		

	}

}
