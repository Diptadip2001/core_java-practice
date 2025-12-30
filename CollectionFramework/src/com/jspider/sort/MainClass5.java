package com.jspider.sort;

public class MainClass5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee e1=new Employee(4,"Diptadip",10000.00);
		Employee e2=new Employee(2,"Ashish",15000.00);
		Employee e3=new Employee(3,"Diya",12000.00);
		Employee e4=new Employee(1,"Nirav",14000.00);
		Employee e[]= {e1,e2,e3,e4};
		for(Employee emp:e)
		System.out.println(emp.toString());

	}

}
