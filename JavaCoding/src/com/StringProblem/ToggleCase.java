package com.StringProblem;

public class ToggleCase {
	public static String toggle(String str) {
		StringBuilder sb=new StringBuilder();
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(Character.isLowerCase(ch)) {
				sb.append(Character.toUpperCase(ch));
			}
			else {
				sb.append(Character.toLowerCase(ch));
			}
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "take u forward IS Awesome";
		System.out.println(toggle(str));
	}

}
