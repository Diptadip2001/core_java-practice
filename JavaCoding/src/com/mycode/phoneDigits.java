package com.mycode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class phoneDigits {
	public static List<String>letterCombination(String digits){
		List<String>ans=new ArrayList<>();
		if(digits.length()==0)
			return ans;
		HashMap<Character,String>hm=new HashMap<>();
		hm.put('2', "abc");
		hm.put('3', "def");
		hm.put('4', "ghi");
		hm.put('5', "jkl");
		hm.put('6', "mno");
		hm.put('7', "pqr");
		hm.put('8', "stuv");
		hm.put('9', "wxyz");
		backtrack(digits,0,hm,new StringBuilder(),ans);
		return ans;
		
	}
	public static void backtrack(String digits,int i,HashMap<Character,String>hm,StringBuilder sb,List<String>ans) {
		 if(i == digits.length()){
	            ans.add(sb.toString());
	            return;
	        }
	        String curr =  hm.get(digits.charAt(i));
	        for(int k =0; k <curr.length(); k++){
	            sb.append(curr.charAt(k));
	            backtrack(digits, i+1, hm,  sb, ans);
	            sb.deleteCharAt(sb.length() -1);
	        }
	    }
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String digits1 = "23";
        List<String> combinations1 =letterCombination(digits1);
        System.out.println("Combinations for " + digits1 + ": " + combinations1);

	}

}
