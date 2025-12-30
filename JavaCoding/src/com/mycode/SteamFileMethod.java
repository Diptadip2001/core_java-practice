package com.mycode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SteamFileMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String>al=Arrays.asList("Lion","Tiger","Bear","Deer","Monkey");
		ArrayList<String>al1=new ArrayList<>();
		ArrayList<String>al2=new ArrayList<>();
//		al.stream().filter(str->str.length()>4).forEach(System.out::println);
		al1=(ArrayList<String>) al.stream().filter(str->str.length()>4).collect(Collectors.toList());
		al2=(ArrayList<String>) al.stream().sorted((a,b)->a.compareTo(b)).collect(Collectors.toList());
		System.out.println(al1);
		System.out.println(al2);

	}

}
