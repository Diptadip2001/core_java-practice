package com.dip.lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Sorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>al=Arrays.asList(2,6,1,7,3,7,9);
		Set<Integer>set1=new HashSet<>(al);
//		((List<Integer>) set1).sort((a,b)->a.compareTo(b));
//		(List<Integer>)set1.forEach(n->System.out.print(n+" "));
		List<Integer>al2=new ArrayList<>(set1);
		al.sort((a,b)->a.compareTo(b));
		al2.forEach(n->System.out.print(n+" "));

	}

}
