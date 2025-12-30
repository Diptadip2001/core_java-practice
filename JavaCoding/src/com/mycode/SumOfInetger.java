package com.mycode;

public class SumOfInetger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Object obj[]= {10,"abc",45.90,20,'A',false};
		int sum=0;
		for (Object i : obj) { 
			if (i instanceof Integer) {
				sum+=(Integer)i;
				 
				}
			
			}
		System.out.println(sum);

	}

}
//package com.mycode;
//
//import java.util.Arrays;
//
//public class SumOfInteger {
//
//    public static void main(String[] args) {
//        Object[] obj = {10, "abc", 45.90, 20, 'A', false};
//
//        // Use Stream API to filter and sum integers
//        int sum = Arrays.stream(obj)
//                        .filter(i -> i instanceof Integer) 
//                        .mapToInt(i -> (Integer) i)         
//                        .sum();                             
//
//        System.out.println(sum);
//    }
//}
