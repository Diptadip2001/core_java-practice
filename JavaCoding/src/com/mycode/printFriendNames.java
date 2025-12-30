package com.mycode;

public class printFriendNames {
	
	
	public static String reverse(String str) {
		StringBuilder sb=new StringBuilder();
		sb.append("Hi ");
		String str1[]=str.split(",");
		for(int i=str1.length-1;i>=0;i--) {
			sb.append(str1[i]);
			if(i>1) {
				sb.append(", ");
			}
			else if(i==1) { 
				sb.append(" ".concat("and").concat(" "));
			
		}
		
		}
		return sb.toString();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub]
		String Str="Mahesh,Suresh,Debesh,Priya";
		String abc=reverse(Str);
		System.out.println(abc);

	}

}
