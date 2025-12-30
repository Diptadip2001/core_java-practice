package com.jspider.Object;

public class Mainclass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student("Diptadip","B.TECH","CSE",2023);
		Student s2=new Student("Ashish","B.TECH","ISE",2023);
		Student s3=new Student("Lawrence","B.TECH","AERO",2024);
		Student s4=new Student("Kunal","B.TECH","IT",2024);
		Student s5=new Student("Vishal","B.TECH","ECE",2024);
		Student s[]= {s1,s2,s3,s4,s5};
		for(Student ss:s) {
			System.out.println(ss.toString());
		}
		

	}

}
