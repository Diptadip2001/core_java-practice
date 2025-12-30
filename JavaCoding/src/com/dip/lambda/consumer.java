package com.dip.lambda;

import java.util.function.Consumer;

public class consumer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Consumer<String>s=message->System.out.println(message);
		Consumer<String>s1=message->System.out.println(new StringBuilder(message).reverse().toString());
//		s.accept("Hello World");
		Consumer<String>s2=message->System.out.println(message.toUpperCase());
		s.andThen(s1).andThen(s2).accept("Hello World");
		

	}

}
