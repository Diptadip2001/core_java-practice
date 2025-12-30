package com.jspider.Object;

public class Employee {
	public Employee(String name, String company, int salary) {
		
		this.name = name;
		this.company = company;
		this.salary = salary;
	}
	String name,company;
	int salary;
	public String toString() {
		return "Employee name is "+ this.name +" "+"Company is"+" "+ this.company +" " +"Salary is "+this.salary;
	}
	
}
