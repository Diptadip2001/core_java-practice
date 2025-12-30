package com.mycode;
import java.util.Scanner;
public class AccountBalance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Please register the pin");
		int registeredpin=sc.nextInt();
		sc.nextLine();
		System.out.println("Please enter the correct pin");
		int enteredpin=sc.nextInt();
		sc.nextLine();
		if(registeredpin==enteredpin) {
			System.out.println("Enter the account balance");
			double accountbalance=sc.nextDouble();
			System.out.println("How much you want to withdraw? ");
			double withdraw=sc.nextDouble();
			System.out.println("Withdrawing amount "+ withdraw);
		if(accountbalance>withdraw) {
			System.out.println("Success");
			accountbalance-=withdraw;
		}
		else {
			System.out.println("Withdraw failed due to insufficient balance");
		}
		
		System.out.println("Account balance is "+accountbalance);
		
	}else {
		
		System.out.println("Entered wrong pin");
	}
	}
	

}
