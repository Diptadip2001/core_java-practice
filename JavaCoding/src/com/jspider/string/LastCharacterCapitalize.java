package com.jspider.string;

public class LastCharacterCapitalize {
	
	public static String uppercase(String str) {
		char ch[] = str.toCharArray();
        for (int i = 0; i < ch.length; i++) {
        	if (i == ch.length - 1 || (ch[i] != ' ' && (i == ch.length - 1 || ch[i + 1] == ' '))) {
                if (ch[i] >= 'a' && ch[i] <= 'z') {
                    ch[i] = (char) (ch[i] - 'a' + 'A');
                }
            } else {
                if (ch[i] >= 'A' && ch[i] <= 'Z') {
                    ch[i] = (char) (ch[i] - 'A' + 'a');
                }
            }
        }
        return(new String(ch));
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Ram is good";
		System.out.println(uppercase(str));

	}

}
