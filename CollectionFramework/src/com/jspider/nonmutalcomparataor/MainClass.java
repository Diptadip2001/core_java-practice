package com.jspider.nonmutalcomparataor;

import java.util.TreeSet;



public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NameComparator namewise=new NameComparator();
		IdComparator idwise =new IdComparator();
		SalaryComaparator salarywise=new SalaryComaparator();
		TreeSet<Employee>emp1=new TreeSet<>(namewise);
		TreeSet<Employee>emp2=new TreeSet<>(idwise);
		TreeSet<Employee>emp3=new TreeSet<>(salarywise);
		emp1.add(new Employee(101,"Diptadip",10000.00));
		emp1.add(new Employee(102,"Diya",15000.00));
		emp1.add(new Employee(103,"Nirav",20000.00));
		emp1.add(new Employee(104,"Ashish",25000.00));
		emp1.add(new Employee(105,"Jishan",30000.00));
		emp2.add(new Employee(101,"Diptadip",10000.00));
		emp2.add(new Employee(102,"Diya",15000.00));
		emp2.add(new Employee(103,"Nirav",20000.00));
		emp2.add(new Employee(104,"Ashish",25000.00));
		emp2.add(new Employee(105,"Jishan",30000.00));
		emp3.add(new Employee(101,"Diptadip",10000.00));
		emp3.add(new Employee(102,"Diya",15000.00));
		emp3.add(new Employee(103,"Nirav",20000.00));
		emp3.add(new Employee(104,"Ashish",25000.00));
		emp3.add(new Employee(105,"Jishan",30000.00));
		System.out.println("Id"+"\t"+"Name"+"\t"+"Salary");
		for(Employee emps:emp1) {
			System.out.printf("%3s",emps.id+"\t"+emps.name+"\t"+emps.Salary);
			System.out.println();
		}
		System.out.println("------------------------------------------------");
		for(Employee emps:emp2) {
			System.out.printf("%3s",emps.id+"\t"+emps.name+"\t"+emps.Salary);
			System.out.println();
		}
		System.out.println("------------------------------------------------");
		for(Employee emps:emp3) {
			System.out.printf("%3s",emps.id+"\t"+emps.name+"\t"+emps.Salary);
			System.out.println();
		}
		
	}

}
