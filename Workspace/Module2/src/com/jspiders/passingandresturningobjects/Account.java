package com.jspiders.passingandresturningobjects;

import java.util.Scanner;


	class Demo2{
		long accountnumber;
		double accountbalance;
		Demo2(long accountnumber,double accountbalance){
			this.accountnumber=accountnumber;
			this.accountbalance=accountbalance;
		}
		
	}
	class Bank{
		static void displayAccountDetails(Demo2 s) {
			if(s!=null){
				System.out.println("Account balance"+s.accountbalance);
				System.out.println("Account number"+s.accountnumber);
			}
		}
		static Demo2 createAccount() {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter account number");
			long l=sc.nextLong();
			System.out.println("Enter account balance");
			double d=sc.nextDouble();
			Demo2 s1=new Demo2(l,d);
			return s1;
		}
	}
	public class Account{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo2 s1=Bank.createAccount();
		Bank.displayAccountDetails(s1);

	}

}
