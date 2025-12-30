package com.jspider.comparator;


//Objects of Employee class are mutually comparable in nature
public class Employee implements Comparable<Employee> {
	Integer id;
	String name;
	Double Salary;
	public Employee(Integer id,String name,Double salary) {
		this.id=id;
		this.name=name;
		this.Salary=salary;
	}
	public int compareTo(Employee e) {
//		if(this.id>e.id) {
//			return 1;
//			
//		}
//		else if(this.id<e.id) {
//			return -1;
//		}
//		else {
//			return 0;
//		}
		return -1*this.name.compareTo(e.name);
	}
}
