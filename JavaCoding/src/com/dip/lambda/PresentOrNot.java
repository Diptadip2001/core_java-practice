package com.dip.lambda;

import java.util.Optional;

public class PresentOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Optional<String>optional=Optional.of("Java");
		optional.ifPresent(s->System.out.println("Value Present "+s));
	}

}
