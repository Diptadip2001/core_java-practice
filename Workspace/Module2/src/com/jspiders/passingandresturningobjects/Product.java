package com.jspiders.passingandresturningobjects;

import java.util.Scanner;

class Demo3{
	int pid;
	double price;
	Demo3(int pid,double price){
		this.pid=pid;
		this.price=price;
	}
}
class Flipkart{
	static void productDetails(Demo3 s1) {
		if(s1!=null){
			System.out.println("Price is "+s1.price);
			System.out.println("Price id is "+s1.pid);
			
		}
	}
	static Demo3 createProduct() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the price");
		double price=sc.nextDouble();
		
		System.out.println("Enter the price id");
		int id=sc.nextInt();
		Demo3 s2=new Demo3(id,price);
		return s2;
	}
}
class Amazon{
	static void productDetails(Demo3 s1) {
		if(s1!=null){
			System.out.println("Price is "+s1.price);
			System.out.println("Price id is "+s1.pid);
			
		}
	}
	static Demo3 createProduct() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the price");
		double price=sc.nextDouble();
		
		System.out.println("Enter the price id");
		int id=sc.nextInt();
		Demo3 s2=new Demo3(id,price);
		return s2;
	}
}

public class Product {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Demo3 s1=Flipkart.createProduct();
		Flipkart.productDetails(s1);
		
		Demo3 s2=Amazon.createProduct();
		Amazon.productDetails(s2);

	}

}
