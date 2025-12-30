package com.jspider.string;

public class Vowels2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Ram is good";
		StringBuilder sb=new StringBuilder();
		
		for(int i=0;i<str.length();i++) {
//			int count=0;
			if((i==0&&str.charAt(i)!=' ')||(str.charAt(i)!=' '&&str.charAt(i-1)==' ')) {
				sb.setLength(0);
				while(i<str.length()&&str.charAt(i)!=' ') {
					sb.append(str.charAt(i));
					
					i++;
				}	
				if(i==str.length()-1) {
					sb.append(str.charAt(i));
				}
				int count=0;
				for(int k=0;k<sb.length();k++) {
					if(sb.charAt(k)=='a'||sb.charAt(k)=='e'||sb.charAt(k)=='i'||sb.charAt(k)=='o'||sb.charAt(k)=='u'||
							sb.charAt(k)=='A'||sb.charAt(k)=='E'||sb.charAt(k)=='I'||sb.charAt(k)=='O'||sb.charAt(k)=='U') {
						count++;
					}
						
				}
				System.out.println(sb+" "+count);
					
			}
				
		}		
	}
		
}


