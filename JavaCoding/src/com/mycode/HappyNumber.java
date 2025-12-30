package com.mycode;

public class HappyNumber {
public static int factor(int n) {
	if(n==0) {
		return 1;
	}
		return n*factor(n-1);
	}
public static int strong_no(int num) {
	int sum=0;
	while(num!=0) {
		int temp=num%10;
		sum+=factor(temp);
		num/=10;
	}
	return sum;
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number=145;
		int a=strong_no(number);
		if(a==number) {
			System.out.println("Strong no");
		}
		else {
			System.out.println("Not a strong no");
		}

	}

}
