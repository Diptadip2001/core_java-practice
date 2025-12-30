package com.jspider.sort;

public class Employee {
	Integer id;
	String name;
	Double Salary;
	public Employee(Integer id,String name,Double salary) {
		this.id=id;
		this.name=name;
		this.Salary=salary;
	}
	public String toString() {
		return this.id+"\t"+this.name+"\t"+this.Salary;
	}

}
