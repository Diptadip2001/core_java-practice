package com.StringProblem;

public class RemoveChar {
	public static String str1(String str1,String str2) {
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<str1.length();i++) {
			if(!str2.contains(Character.toString(str1.charAt(i)))){
				sb.append(str1.charAt(i));
			}
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String str="a";
//		System.out.println(str);
		String str1 = "xyzpw";
		String str2 = "lmno";
		System.out.println(str1(str1, str2));
		

	}

}
