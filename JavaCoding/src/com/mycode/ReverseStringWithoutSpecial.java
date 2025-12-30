package com.mycode;
//abcd@gh
//gh@dcba
//hgdc@ba
public class ReverseStringWithoutSpecial {
	public static String reverseWithoutSpecial(String str) {

		char ch[]=str.toCharArray();
int i=0;
int h=str.length()-1;
while(i<h) {
	char temp=ch[i];
	ch[i]=ch[h];
	ch[h]=temp;
	i++;h--;
	if(!Character.isAlphabetic(ch[i])) {
		i++;
	}
	else if(!Character.isAlphabetic(ch[h])) {
		h--;
	}
	
}
String str1=new String(ch);
return str1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abcd@gh";
		System.out.println(reverseWithoutSpecial(str));

	}

}
