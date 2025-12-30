package com.practice.coding;

public class NumberToWords {
	public static String numberToWords(int num) {
		String s="";
		String units[]= {"","one","two","three","four","five","six","seven","eight","nine","ten","eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen"
	};
		String tens[]= {"","","twenty","thirty","fourty","fifty","sixty","seventy","eighty","ninety"};
	
	String word="";
	if(num==0) {
		return "";
	}
	else {
		if(num/100>0) {
			word+=units[num/100]+" "+"hundred";
			num=num%100;
		}
		if(num<20) {
			word+=units[num];
		}
		else {
			word+=tens[num/10];
			if(num%10>0) {
				word+="-"+units[num%10];
			}
		}
	}
	return word.trim();
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(numberToWords(123));

	}

}
