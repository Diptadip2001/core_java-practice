package com.practice.coding;

public class NumberToWordsDiff { 
	public static String numToWords(int n) {
		String one[]= {"","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
		String tens[]= {"Ten","Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen"};
		String multens[]= {"","","Twenty","Thirty","Fourty","Fifty","Sixty","Seventy","Eighty","Ninety"};
		if(n<10) {
			return one[n];
		}
		if(n<20) {
			return tens[n-10];
		}
		if(n<100) {
			return multens[n/10]+"-"+one[n%10];
		}
		return one[n/100]+" "+"hundred"+numToWords(n%100);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(numToWords(123));
	}

}
