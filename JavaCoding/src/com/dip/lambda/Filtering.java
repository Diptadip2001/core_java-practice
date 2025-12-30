package com.dip.lambda;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Filtering {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String>al=Arrays.asList("Java","JavaScript","React.JS","Node.JS");
		List<String>al2=al.stream().filter(s->s.startsWith("J")).collect(Collectors.toList());
		al2.forEach(n->System.out.print(n+" "));

	}

}
