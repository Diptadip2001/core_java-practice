package com.mycode;

public class checkString {
	public static int checkStringequal(String str1,String str2) {
		if(str2.length()>str1.length()) {
			return -1;
		}
		else {
			for(int i=0;i<str1.length();i++) {
				
					if(str1.charAt(i)!=str2.charAt(i)) {
						return i;
					}
				
			}
		}
		return 0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="Geeks";
		String str2="Greks";
		int result=checkStringequal(str1, str2);
		if(result==-1) {
			System.out.println("Second String is larger");
		}
		else if(result==0) {
			System.out.println("Two Strings are equal");
		}else {
			System.out.println("Distinction found at "+result );
		}

	}

}
