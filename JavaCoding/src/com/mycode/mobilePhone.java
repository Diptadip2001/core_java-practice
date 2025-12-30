package com.mycode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class mobilePhone {
	public static List<String> phone(String digits){
		List<String>ans=new ArrayList<>();
		HashMap<Character,String>hm=new HashMap<>();
		if(digits.length()==0) {
			return ans;
		}
		hm.put('1', "abc");
		hm.put('2', "def");
		hm.put('3', "ghi");
		hm.put('4', "jkl");
		hm.put('5', "mno");
		hm.put('6', "pqr");
		hm.put('7', "stuv");
		hm.put('8', "wxyz");
		backtrack(digits,0,hm,new StringBuilder(),ans);
		return ans;
		
	}
	public static void backtrack(String digits,int i,HashMap<Character,String>hm,StringBuilder sb,List<String> ans) {
		if(i==digits.length()) {
			ans.add(sb.toString());
			return;
		}
		String curr=hm.get(digits.charAt(i));
			for(int k=0;k<curr.length();k++) {
				sb.append(curr.charAt(k));
				backtrack(digits,i+1,hm,sb,ans);
				sb.deleteCharAt(sb.length()-1);
			}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String digits1 = "23";
        List<String> combinations1 =phone(digits1);
        System.out.println("Combinations for " + digits1 + ": " + combinations1);


	}

}
