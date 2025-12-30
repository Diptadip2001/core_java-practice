package com.mycode;
//India is country My
//My country is India
//

public class reverseSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="India is country My";
		String str1[]=str.split(" ");
		StringBuilder sb=new StringBuilder();
		
		for(int i=str1.length-1;i>=0;i--) {
			sb.append(str1[i]+" ").trimToSize();;
		}
		System.out.println(sb);
	}

}
