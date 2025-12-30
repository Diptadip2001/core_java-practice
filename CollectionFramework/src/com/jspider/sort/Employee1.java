package com.jspider.sort;

public class Employee1 implements Comparable<Employee1> {
	Integer id;
	String name;
	Double Salary;
	public Employee1(Integer id,String name,Double Salary){
		this.id=id;
		this.name=name;
		this.Salary=Salary;
		
	}
	public int compareTo(Employee1 e1) {
	return this.id.compareTo(e1.id);
	}

}
