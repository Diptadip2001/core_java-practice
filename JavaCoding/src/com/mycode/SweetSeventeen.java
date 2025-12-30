package com.mycode;

import java.util.HashMap;

public class SweetSeventeen {
	public static int sweet(String str) {
		HashMap<Character,Integer>h1=new HashMap<>();
		h1.put('A', 10);
		h1.put('B', 11);
		h1.put('C', 12);
		h1.put('D', 13);
		h1.put('E', 14);
		h1.put('F', 15);
		h1.put('G', 16);
		h1.put('H', 17);
		int number=0;
		int k=0;
		for(int i=str.length()-1;i>=0;i--) {
			
			if((str.charAt(i)>='a'&&str.charAt(i)<='z')||(str.charAt(i)>='A'&&str.charAt(i)<='Z')) {
				number=number+h1.get(str.charAt(i))*(int)Math.pow(17, k++);
			}
			else {
				number=number+((str.charAt(i)-'0')*(int)Math.pow(17, k++));
			}
		}
		return number;
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="23GF";
		System.out.println(sweet(str));

	}

}
